package com.example.viewmodel

import android.app.Application
import android.content.Context
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.audio.AudioPlaybackState
import com.example.audio.TeluguAudioEngine
import com.example.data.catalog.TeluguStoryCatalog
import com.example.data.local.BookmarkedStoryEntity
import com.example.data.local.EpisodeStateEntity
import com.example.data.local.KathaDatabase
import com.example.data.local.KathaRepository
import com.example.data.local.TransactionEntity
import com.example.data.local.UserPreferences
import com.example.data.local.UserPreferencesRepository
import com.example.data.model.AppNotificationItem
import com.example.data.model.CoinPack
import com.example.data.model.StoryCategory
import com.example.data.model.SubscriptionPlan
import com.example.data.model.TeluguEpisode
import com.example.data.model.TeluguStory
import com.example.notifications.KathaNotificationManager
import com.example.security.PaymentGatewayManager
import com.example.security.PaymentRequest
import com.example.security.PaymentResult
import com.example.security.VipPassVerifier
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

enum class MainTab {
    HOME, EXPLORE, LIBRARY, PREMIUM
}

sealed class CheckoutTarget {
    data class Subscription(val plan: SubscriptionPlan) : CheckoutTarget()
    data class Coins(val pack: CoinPack) : CheckoutTarget()

    val titleTelugu: String
        get() = when (this) {
            is Subscription -> plan.teluguTitle
            is Coins -> "${pack.coins + pack.bonusCoins} కాయిన్స్ ప్యాక్"
        }

    val amountInr: Int
        get() = when (this) {
            is Subscription -> plan.priceInr
            is Coins -> pack.priceInr
        }
}

data class KathaUiState(
    val selectedTab: MainTab = MainTab.HOME,
    val selectedCategory: StoryCategory = StoryCategory.ALL,
    val searchQuery: String = "",
    val selectedStoryId: String? = null,
    val isFullPlayerVisible: Boolean = false,
    val isNotificationsSheetOpen: Boolean = false,
    val isVipDialogOpen: Boolean = false,
    val lockedEpisodePrompt: Pair<TeluguStory, TeluguEpisode>? = null,
    val checkoutTarget: CheckoutTarget? = null,
    val isCheckoutProcessing: Boolean = false,
    val checkoutError: String? = null,
    val vipPasswordError: String? = null,
    val downloadingEpisodeIds: Set<String> = emptySet(),
    val stories: List<TeluguStory> = TeluguStoryCatalog.stories,
    val notifications: List<AppNotificationItem> = TeluguStoryCatalog.initialNotifications,
    val preferences: UserPreferences = UserPreferences(),
    val episodeStates: Map<String, EpisodeStateEntity> = emptyMap(),
    val bookmarkedStoryIds: Set<String> = emptySet(),
    val listeningHistory: List<EpisodeStateEntity> = emptyList(),
    val offlineEpisodes: List<EpisodeStateEntity> = emptyList(),
    val transactions: List<TransactionEntity> = emptyList(),
    val playback: AudioPlaybackState = AudioPlaybackState(),
    val isLivePaymentGatewayConfigured: Boolean = false
) {
    val selectedStory: TeluguStory?
        get() = selectedStoryId?.let { TeluguStoryCatalog.findStory(it) }

    val unreadNotificationCount: Int
        get() = notifications.count { it.isUnread }

    fun isEpisodeUnlocked(episode: TeluguEpisode): Boolean {
        if (episode.isFreeByDefault) return true
        if (preferences.hasUnlimitedFreeAccess) return true
        return episodeStates[episode.id]?.isUnlockedWithCoins == true
    }

    val totalOfflineBytes: Long
        get() = offlineEpisodes.sumOf { it.offlineFileSizeBytes }
}

class KathaViewModel(application: Application) : AndroidViewModel(application) {

    private val database = KathaDatabase.getInstance(application)
    private val repository = KathaRepository(
        dao = database.kathaDao(),
        prefsRepo = UserPreferencesRepository(application)
    )
    private val paymentGateway = PaymentGatewayManager()
    private val notificationManager = KathaNotificationManager(application)

    private val audioEngine = TeluguAudioEngine(
        context = application,
        onProgressTick = { storyId, episodeId, posSeconds, completed ->
            viewModelScope.launch {
                repository.updatePlaybackProgress(storyId, episodeId, posSeconds, completed)
            }
        },
        onEpisodeFinished = { story, episode ->
            viewModelScope.launch {
                autoPlayNextIfUnlocked(story, episode)
            }
        }
    )

    private val _toastEvents = MutableSharedFlow<String>(extraBufferCapacity = 8)
    val toastEvents: SharedFlow<String> = _toastEvents.asSharedFlow()

    private val _navState = MutableStateFlow(NavUiSlice())

    private data class NavUiSlice(
        val selectedTab: MainTab = MainTab.HOME,
        val selectedCategory: StoryCategory = StoryCategory.ALL,
        val searchQuery: String = "",
        val selectedStoryId: String? = null,
        val isFullPlayerVisible: Boolean = false,
        val isNotificationsSheetOpen: Boolean = false,
        val isVipDialogOpen: Boolean = false,
        val lockedEpisodePrompt: Pair<TeluguStory, TeluguEpisode>? = null,
        val checkoutTarget: CheckoutTarget? = null,
        val isCheckoutProcessing: Boolean = false,
        val checkoutError: String? = null,
        val vipPasswordError: String? = null,
        val downloadingEpisodeIds: Set<String> = emptySet(),
        val notifications: List<AppNotificationItem> = TeluguStoryCatalog.initialNotifications
    )

    private data class PersistedSlice(
        val preferences: UserPreferences = UserPreferences(),
        val episodeStates: Map<String, EpisodeStateEntity> = emptyMap(),
        val bookmarks: Set<String> = emptySet(),
        val history: List<EpisodeStateEntity> = emptyList(),
        val offline: List<EpisodeStateEntity> = emptyList(),
        val transactions: List<TransactionEntity> = emptyList()
    )

    private val persistedPrimaryFlow = combine(
        repository.userPreferences,
        repository.allEpisodeStates,
        repository.bookmarks
    ) { prefs: UserPreferences, states: List<EpisodeStateEntity>, bookmarks: List<BookmarkedStoryEntity> ->
        Triple(prefs, states.associateBy { it.episodeId }, bookmarks.map { it.storyId }.toSet())
    }

    private val persistedSecondaryFlow = combine(
        repository.listeningHistory,
        repository.offlineEpisodes,
        repository.transactions
    ) { history, offline, txs ->
        Triple(history, offline, txs)
    }

    private val persistedFlow = combine(persistedPrimaryFlow, persistedSecondaryFlow) { p1, p2 ->
        PersistedSlice(
            preferences = p1.first,
            episodeStates = p1.second,
            bookmarks = p1.third,
            history = p2.first,
            offline = p2.second,
            transactions = p2.third
        )
    }

    val uiState: StateFlow<KathaUiState> = combine(
        _navState,
        persistedFlow,
        audioEngine.playbackState
    ) { nav, persisted, playback ->
        KathaUiState(
            selectedTab = nav.selectedTab,
            selectedCategory = nav.selectedCategory,
            searchQuery = nav.searchQuery,
            selectedStoryId = nav.selectedStoryId,
            isFullPlayerVisible = nav.isFullPlayerVisible,
            isNotificationsSheetOpen = nav.isNotificationsSheetOpen,
            isVipDialogOpen = nav.isVipDialogOpen,
            lockedEpisodePrompt = nav.lockedEpisodePrompt,
            checkoutTarget = nav.checkoutTarget,
            isCheckoutProcessing = nav.isCheckoutProcessing,
            checkoutError = nav.checkoutError,
            vipPasswordError = nav.vipPasswordError,
            downloadingEpisodeIds = nav.downloadingEpisodeIds,
            notifications = nav.notifications,
            preferences = persisted.preferences,
            episodeStates = persisted.episodeStates,
            bookmarkedStoryIds = persisted.bookmarks,
            listeningHistory = persisted.history,
            offlineEpisodes = persisted.offline,
            transactions = persisted.transactions,
            playback = playback,
            isLivePaymentGatewayConfigured = paymentGateway.isLiveGatewayConfigured
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = KathaUiState(
            isLivePaymentGatewayConfigured = paymentGateway.isLiveGatewayConfigured
        )
    )

    // --- Navigation & Filtering ---

    fun selectTab(tab: MainTab) {
        _navState.update { it.copy(selectedTab = tab, selectedStoryId = null, isFullPlayerVisible = false) }
    }

    fun selectCategory(category: StoryCategory) {
        _navState.update { it.copy(selectedCategory = category) }
    }

    fun updateSearchQuery(query: String) {
        _navState.update { it.copy(searchQuery = query) }
    }

    fun openStoryDetail(storyId: String) {
        _navState.update { it.copy(selectedStoryId = storyId, isFullPlayerVisible = false) }
    }

    fun closeStoryDetail() {
        _navState.update { it.copy(selectedStoryId = null) }
    }

    fun openFullPlayer() {
        if (uiState.value.playback.currentEpisode != null) {
            _navState.update { it.copy(isFullPlayerVisible = true) }
        }
    }

    fun closeFullPlayer() {
        _navState.update { it.copy(isFullPlayerVisible = false) }
    }

    fun setNotificationsSheetOpen(open: Boolean) {
        _navState.update { slice ->
            val updatedNotifs = if (open) slice.notifications.map { it.copy(isUnread = false) } else slice.notifications
            slice.copy(isNotificationsSheetOpen = open, notifications = updatedNotifs)
        }
    }

    fun setVipDialogOpen(open: Boolean) {
        _navState.update { it.copy(isVipDialogOpen = open, vipPasswordError = null) }
    }

    fun dismissLockedEpisodePrompt() {
        _navState.update { it.copy(lockedEpisodePrompt = null) }
    }

    // --- Audio Playback ---

    fun onEpisodeTapped(story: TeluguStory, episode: TeluguEpisode, openPlayer: Boolean = true) {
        val current = uiState.value
        if (!current.isEpisodeUnlocked(episode)) {
            _navState.update { it.copy(lockedEpisodePrompt = story to episode) }
            return
        }
        val state = current.episodeStates[episode.id]
        val startPos = if (state != null && !state.isCompleted) state.lastPositionSeconds else 0
        audioEngine.playEpisode(
            story = story,
            episode = episode,
            offlineFilePath = state?.offlineFilePath,
            startPositionSeconds = startPos
        )
        if (openPlayer) {
            _navState.update { it.copy(isFullPlayerVisible = true) }
        }
    }

    fun playStoryFromResumeOrFirst(story: TeluguStory) {
        val current = uiState.value
        val resumed = story.episodes
            .mapNotNull { ep -> current.episodeStates[ep.id]?.let { ep to it } }
            .maxByOrNull { it.second.lastPlayedAtMillis }
            ?.first
        val targetEpisode = resumed ?: story.episodes.firstOrNull() ?: return
        onEpisodeTapped(story, targetEpisode, openPlayer = true)
    }

    fun togglePlayPause() = audioEngine.togglePlayPause()
    fun seekTo(seconds: Int) = audioEngine.seekTo(seconds)
    fun seekBy(deltaSeconds: Int) = audioEngine.seekBy(deltaSeconds)
    fun setPlaybackSpeed(speed: Float) = audioEngine.setPlaybackSpeed(speed)
    fun setSleepTimer(minutes: Int?) {
        audioEngine.setSleepTimer(minutes)
        val msg = if (minutes == null) "స్లీప్ టైమర్ ఆఫ్ చేయబడింది" else "$minutes నిమిషాల స్లీప్ టైమర్ సెట్ చేయబడింది"
        _toastEvents.tryEmit(msg)
    }

    fun playNextEpisode() {
        val pb = uiState.value.playback
        val story = pb.currentStory ?: return
        val ep = pb.currentEpisode ?: return
        val next = story.episodes.firstOrNull { it.episodeNumber == ep.episodeNumber + 1 }
        if (next != null) {
            onEpisodeTapped(story, next, openPlayer = uiState.value.isFullPlayerVisible)
        } else {
            _toastEvents.tryEmit("ఇది ఈ సిరీస్‌లో చివరి ఎపిసోడ్")
        }
    }

    fun playPreviousEpisode() {
        val pb = uiState.value.playback
        val story = pb.currentStory ?: return
        val ep = pb.currentEpisode ?: return
        val prev = story.episodes.firstOrNull { it.episodeNumber == ep.episodeNumber - 1 }
        if (prev != null) {
            onEpisodeTapped(story, prev, openPlayer = uiState.value.isFullPlayerVisible)
        }
    }

    private fun autoPlayNextIfUnlocked(story: TeluguStory, finished: TeluguEpisode) {
        val next = story.episodes.firstOrNull { it.episodeNumber == finished.episodeNumber + 1 } ?: return
        if (uiState.value.isEpisodeUnlocked(next)) {
            onEpisodeTapped(story, next, openPlayer = uiState.value.isFullPlayerVisible)
        }
    }

    // --- Offline Download ---

    fun downloadEpisodeOffline(story: TeluguStory, episode: TeluguEpisode) {
        val current = uiState.value
        if (!current.isEpisodeUnlocked(episode)) {
            _navState.update { it.copy(lockedEpisodePrompt = story to episode) }
            return
        }
        if (episode.id in current.downloadingEpisodeIds) return

        viewModelScope.launch {
            _navState.update { it.copy(downloadingEpisodeIds = it.downloadingEpisodeIds + episode.id) }
            val result = audioEngine.downloadEpisodeOffline(episode)
            result.onSuccess { (filePath, sizeBytes) ->
                repository.markEpisodeDownloaded(story.id, episode.id, filePath, sizeBytes)
                _toastEvents.tryEmit("ఆఫ్‌లైన్ డౌన్‌లోడ్ పూర్తయింది: ఎపిసోడ్ ${episode.episodeNumber}")
                if (uiState.value.preferences.notifNewEpisodes) {
                    notificationManager.sendTeluguPushNotification(
                        title = "ఆఫ్‌లైన్ డౌన్‌లోడ్ సిద్ధం 🎧",
                        body = "${story.teluguTitle} - ఎపిసోడ్ ${episode.episodeNumber} ఇప్పుడు ఇంటర్నెట్ లేకుండా వినవచ్చు.",
                        storyId = story.id
                    )
                }
            }.onFailure {
                _toastEvents.tryEmit("డౌన్‌లోడ్ విఫలమైంది. దయచేసి మళ్లీ ప్రయత్నించండి.")
            }
            _navState.update { it.copy(downloadingEpisodeIds = it.downloadingEpisodeIds - episode.id) }
        }
    }

    fun deleteOfflineEpisode(episodeId: String) {
        viewModelScope.launch {
            val state = repository.getEpisodeState(episodeId)
            audioEngine.deleteOfflineFile(state?.offlineFilePath)
            repository.removeOfflineDownload(episodeId)
            _toastEvents.tryEmit("ఆఫ్‌లైన్ ఫైల్ తొలగించబడింది")
        }
    }

    // --- Bookmarks ---

    fun toggleBookmark(storyId: String) {
        val isBookmarked = storyId in uiState.value.bookmarkedStoryIds
        viewModelScope.launch {
            repository.toggleBookmark(storyId, isBookmarked)
            _toastEvents.tryEmit(
                if (isBookmarked) "నా లిస్ట్ నుండి తొలగించబడింది" else "నా లిస్ట్‌లో సేవ్ చేయబడింది ❤️"
            )
        }
    }

    // --- Coin Unlock & VIP Password Unlock ---

    fun unlockEpisodeWithCoins(story: TeluguStory, episode: TeluguEpisode) {
        viewModelScope.launch {
            val success = repository.markEpisodeUnlockedWithCoins(story.id, episode.id, episode.coinCost)
            if (success) {
                _navState.update { it.copy(lockedEpisodePrompt = null) }
                _toastEvents.tryEmit("ఎపిసోడ్ ${episode.episodeNumber} అన్‌లాక్ చేయబడింది! 🪙")
                onEpisodeTapped(story, episode, openPlayer = true)
            } else {
                _toastEvents.tryEmit("తగినన్ని కాయిన్స్ లేవు. ప్రీమియం లేదా VIP పాస్‌వర్డ్ ఉపయోగించండి.")
                _navState.update {
                    it.copy(lockedEpisodePrompt = null, selectedTab = MainTab.PREMIUM, selectedStoryId = null)
                }
            }
        }
    }

    fun verifyAndApplyVipPassword(password: String) {
        if (VipPassVerifier.verify(password)) {
            viewModelScope.launch {
                repository.setVipPasswordUnlocked(true)
                _navState.update {
                    it.copy(
                        isVipDialogOpen = false,
                        vipPasswordError = null,
                        lockedEpisodePrompt = null
                    )
                }
                _toastEvents.tryEmit("VIP ఆల్-యాక్సెస్ అన్‌లాక్ అయింది! అన్ని తెలుగు కథలు ఉచితం 👑")
                addInAppNotification(
                    title = "VIP ఉచిత పాస్ యాక్టివేట్ అయింది 👑",
                    body = "ఇప్పుడు అన్ని తెలుగు ఆడియో సిరీస్‌లు కాయిన్స్ లేకుండా, ప్రకటనలు లేకుండా వినవచ్చు!",
                    storyId = null
                )
            }
        } else {
            _navState.update {
                it.copy(vipPasswordError = "తప్పు పాస్‌వర్డ్! దయచేసి సరైన VIP పాస్‌వర్డ్ నమోదు చేయండి.")
            }
        }
    }

    fun lockVipPasswordMode() {
        viewModelScope.launch {
            repository.setVipPasswordUnlocked(false)
            _toastEvents.tryEmit("VIP పాస్ లాక్ చేయబడింది")
        }
    }

    // --- Payment Gateway Checkout ---

    fun startCheckout(target: CheckoutTarget) {
        _navState.update {
            it.copy(checkoutTarget = target, checkoutError = null, isCheckoutProcessing = false)
        }
    }

    fun dismissCheckout() {
        if (!_navState.value.isCheckoutProcessing) {
            _navState.update { it.copy(checkoutTarget = null, checkoutError = null) }
        }
    }

    fun launchUpiAppCheckout(context: Context, target: CheckoutTarget): Boolean {
        return paymentGateway.launchUpiAppIntentIfAvailable(
            context = context,
            amountInr = target.amountInr,
            orderTitle = target.titleTelugu
        )
    }

    fun submitPayment(request: PaymentRequest) {
        val target = _navState.value.checkoutTarget ?: return
        viewModelScope.launch {
            _navState.update { it.copy(isCheckoutProcessing = true, checkoutError = null) }
            when (val result = paymentGateway.processCheckout(request)) {
                is PaymentResult.ValidationError -> {
                    _navState.update {
                        it.copy(isCheckoutProcessing = false, checkoutError = result.messageTelugu)
                    }
                }

                is PaymentResult.GatewayError -> {
                    _navState.update {
                        it.copy(isCheckoutProcessing = false, checkoutError = result.messageTelugu)
                    }
                }

                is PaymentResult.Success -> {
                    when (target) {
                        is CheckoutTarget.Subscription -> {
                            repository.activateSubscription(
                                planTitle = target.plan.teluguTitle,
                                durationDays = target.plan.durationDays
                            )
                            _toastEvents.tryEmit("${target.plan.teluguTitle} యాక్టివేట్ అయింది! 👑")
                        }

                        is CheckoutTarget.Coins -> {
                            val totalCoins = target.pack.coins + target.pack.bonusCoins
                            repository.addCoins(totalCoins)
                            _toastEvents.tryEmit("$totalCoins కాయిన్స్ మీ వాలెట్‌లో జమ అయ్యాయి! 🪙")
                        }
                    }

                    repository.recordTransaction(
                        TransactionEntity(
                            transactionId = result.transactionId,
                            title = target.titleTelugu,
                            amountInr = target.amountInr,
                            paymentMethod = request.method.labelEnglish,
                            maskedInstrument = result.maskedInstrument,
                            status = result.modeLabel
                        )
                    )

                    notificationManager.sendTeluguPushNotification(
                        title = "పేమెంట్ విజయవంతమైంది ✅",
                        body = "${target.titleTelugu} (₹${target.amountInr}) • రసీదు: ${result.transactionId}",
                        storyId = null
                    )

                    addInAppNotification(
                        title = "పేమెంట్ విజయవంతమైంది ✅",
                        body = "${target.titleTelugu} • ₹${target.amountInr} (${result.transactionId})",
                        storyId = null
                    )

                    _navState.update {
                        it.copy(
                            checkoutTarget = null,
                            isCheckoutProcessing = false,
                            checkoutError = null
                        )
                    }
                }
            }
        }
    }

    // --- Push Notifications ---

    fun updateNotificationPref(
        newEpisodes: Boolean? = null,
        dailyReminder: Boolean? = null,
        vipOffers: Boolean? = null
    ) {
        viewModelScope.launch {
            repository.updateNotificationSettings(newEpisodes, dailyReminder, vipOffers)
        }
    }

    fun sendTestPushNotification(): Boolean {
        val story = TeluguStoryCatalog.stories.first()
        val sent = notificationManager.sendTeluguPushNotification(
            title = "కొత్త తెలుగు ఎపిసోడ్ సిద్ధం! 🎙️",
            body = "${story.teluguTitle}: మీకు నచ్చిన సస్పెన్స్ సిరీస్ కొత్త ఎపిసోడ్ ఇప్పుడు వినండి.",
            storyId = story.id
        )
        if (sent) {
            addInAppNotification(
                title = "కొత్త తెలుగు ఎపిసోడ్ సిద్ధం! 🎙️",
                body = "${story.teluguTitle}: పుష్ నోటిఫికేషన్ విజయవంతంగా పంపబడింది.",
                storyId = story.id
            )
            _toastEvents.tryEmit("పుష్ నోటిఫికేషన్ పంపబడింది 🔔")
        } else {
            _toastEvents.tryEmit("దయచేసి నోటిఫికేషన్ అనుమతి (Permission) ఇవ్వండి")
        }
        return sent
    }

    fun hasNotificationPermission(): Boolean = notificationManager.hasNotificationPermission()

    private fun addInAppNotification(title: String, body: String, storyId: String?) {
        val item = AppNotificationItem(
            id = "notif_${System.currentTimeMillis()}",
            title = title,
            body = body,
            timestampLabel = "ఇప్పుడే",
            storyId = storyId,
            isUnread = false
        )
        _navState.update { it.copy(notifications = listOf(item) + it.notifications) }
    }

    override fun onCleared() {
        super.onCleared()
        audioEngine.release()
    }
}
