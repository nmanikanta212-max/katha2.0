package com.example

import android.Manifest
import android.content.Intent
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LibraryMusic
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.LibraryMusic
import androidx.compose.material.icons.outlined.WorkspacePremium
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ui.screens.AudioPlayerScreen
import com.example.ui.screens.ExploreScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.KathaTopBar
import com.example.ui.screens.LibraryScreen
import com.example.ui.screens.LockedEpisodeSheet
import com.example.ui.screens.MiniAudioPlayerBar
import com.example.ui.screens.NotificationCenterSheet
import com.example.ui.screens.PaymentCheckoutSheet
import com.example.ui.screens.PremiumScreen
import com.example.ui.screens.StoryDetailScreen
import com.example.ui.screens.VipPasswordUnlockDialog
import com.example.ui.theme.CrimsonPrimary
import com.example.ui.theme.ElevatedCardHighlight
import com.example.ui.theme.KathaFmTheme
import com.example.ui.theme.MidnightSurface
import com.example.ui.theme.ObsidianBg
import com.example.ui.theme.RoyalGold
import com.example.ui.theme.TextMuted
import com.example.viewmodel.KathaViewModel
import com.example.viewmodel.MainTab

class MainActivity : ComponentActivity() {

    private val viewModel: KathaViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        handleDeepLinkIntent(intent)
        setContent {
            KathaFmTheme {
                KathaFmApp(viewModel = viewModel)
            }
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        handleDeepLinkIntent(intent)
    }

    private fun handleDeepLinkIntent(intent: Intent?) {
        val storyId = intent?.getStringExtra("extra_story_id")
        if (!storyId.isNullOrBlank()) {
            viewModel.openStoryDetail(storyId)
        }
    }
}

@Composable
private fun KathaFmApp(viewModel: KathaViewModel) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }
    val context = LocalContext.current

    val notificationPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            viewModel.sendTestPushNotification()
        }
    }

    LaunchedEffect(Unit) {
        viewModel.toastEvents.collect { msg ->
            snackbarHostState.showSnackbar(msg)
        }
    }

    val hasMiniPlayer = uiState.playback.currentEpisode != null && !uiState.isFullPlayerVisible
    val contentBottomPadding = if (hasMiniPlayer) 96 else 24

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(ObsidianBg)
    ) {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = ObsidianBg,
            contentWindowInsets = WindowInsets(0, 0, 0, 0),
            snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
            topBar = {
                if (uiState.selectedStory == null && !uiState.isFullPlayerVisible) {
                    KathaTopBar(
                        preferences = uiState.preferences,
                        unreadNotifications = uiState.unreadNotificationCount,
                        onVipPillClick = {
                            if (uiState.preferences.hasUnlimitedFreeAccess) {
                                viewModel.selectTab(MainTab.PREMIUM)
                            } else {
                                viewModel.setVipDialogOpen(true)
                            }
                        },
                        onNotificationsClick = { viewModel.setNotificationsSheetOpen(true) }
                    )
                }
            },
            bottomBar = {
                if (!uiState.isFullPlayerVisible) {
                    Column(modifier = Modifier.background(ObsidianBg)) {
                        if (hasMiniPlayer) {
                            MiniAudioPlayerBar(
                                playback = uiState.playback,
                                onExpand = { viewModel.openFullPlayer() },
                                onTogglePlayPause = { viewModel.togglePlayPause() },
                                onNext = { viewModel.playNextEpisode() }
                            )
                        }
                        if (uiState.selectedStory == null) {
                            KathaBottomNavigationBar(
                                selectedTab = uiState.selectedTab,
                                isVipActive = uiState.preferences.hasUnlimitedFreeAccess,
                                onSelectTab = { viewModel.selectTab(it) }
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                val activeStory = uiState.selectedStory
                if (activeStory != null) {
                    StoryDetailScreen(
                        story = activeStory,
                        uiState = uiState,
                        onBack = { viewModel.closeStoryDetail() },
                        onToggleBookmark = { viewModel.toggleBookmark(activeStory.id) },
                        onPlayEpisode = { ep -> viewModel.onEpisodeTapped(activeStory, ep) },
                        onDownloadEpisode = { ep -> viewModel.downloadEpisodeOffline(activeStory, ep) },
                        onDeleteOfflineEpisode = { epId -> viewModel.deleteOfflineEpisode(epId) },
                        onOpenVipDialog = { viewModel.setVipDialogOpen(true) },
                        bottomPaddingDp = contentBottomPadding
                    )
                } else {
                    when (uiState.selectedTab) {
                        MainTab.HOME -> HomeScreen(
                            uiState = uiState,
                            onSelectCategory = { viewModel.selectCategory(it) },
                            onOpenStory = { viewModel.openStoryDetail(it) },
                            onPlayStory = { viewModel.playStoryFromResumeOrFirst(it) },
                            onToggleBookmark = { viewModel.toggleBookmark(it) },
                            onOpenVipDialog = { viewModel.setVipDialogOpen(true) },
                            onOpenPremiumTab = { viewModel.selectTab(MainTab.PREMIUM) },
                            bottomPaddingDp = contentBottomPadding
                        )

                        MainTab.EXPLORE -> ExploreScreen(
                            uiState = uiState,
                            onSearchQueryChange = { viewModel.updateSearchQuery(it) },
                            onSelectCategory = { viewModel.selectCategory(it) },
                            onOpenStory = { viewModel.openStoryDetail(it) },
                            onPlayStory = { viewModel.playStoryFromResumeOrFirst(it) },
                            bottomPaddingDp = contentBottomPadding
                        )

                        MainTab.LIBRARY -> LibraryScreen(
                            uiState = uiState,
                            onPlayEpisode = { story, ep -> viewModel.onEpisodeTapped(story, ep) },
                            onDeleteOfflineEpisode = { viewModel.deleteOfflineEpisode(it) },
                            onOpenStory = { viewModel.openStoryDetail(it) },
                            onExploreClick = { viewModel.selectTab(MainTab.EXPLORE) },
                            bottomPaddingDp = contentBottomPadding
                        )

                        MainTab.PREMIUM -> PremiumScreen(
                            uiState = uiState,
                            onVerifyVipPassword = { viewModel.verifyAndApplyVipPassword(it) },
                            onLockVipPassword = { viewModel.lockVipPasswordMode() },
                            onSelectCheckout = { viewModel.startCheckout(it) },
                            bottomPaddingDp = contentBottomPadding
                        )
                    }
                }
            }
        }

        // Full-Screen Audio Player Overlay
        AnimatedVisibility(
            visible = uiState.isFullPlayerVisible && uiState.playback.currentEpisode != null,
            enter = slideInVertically(initialOffsetY = { it }) + fadeIn(),
            exit = slideOutVertically(targetOffsetY = { it }) + fadeOut()
        ) {
            AudioPlayerScreen(
                uiState = uiState,
                onCollapse = { viewModel.closeFullPlayer() },
                onTogglePlayPause = { viewModel.togglePlayPause() },
                onSeekTo = { viewModel.seekTo(it) },
                onSeekBy = { viewModel.seekBy(it) },
                onNextEpisode = { viewModel.playNextEpisode() },
                onPrevEpisode = { viewModel.playPreviousEpisode() },
                onCycleSpeed = { viewModel.setPlaybackSpeed(it) },
                onCycleSleepTimer = { viewModel.setSleepTimer(it) },
                onDownloadCurrent = {
                    val story = uiState.playback.currentStory
                    val ep = uiState.playback.currentEpisode
                    if (story != null && ep != null) {
                        viewModel.downloadEpisodeOffline(story, ep)
                    }
                },
                onUpgradeAdFreeClick = {
                    viewModel.closeFullPlayer()
                    viewModel.selectTab(MainTab.PREMIUM)
                }
            )
        }

        // VIP Password Unlock Modal Dialog
        if (uiState.isVipDialogOpen) {
            VipPasswordUnlockDialog(
                errorMessage = uiState.vipPasswordError,
                onDismiss = { viewModel.setVipDialogOpen(false) },
                onSubmitPassword = { viewModel.verifyAndApplyVipPassword(it) }
            )
        }

        // Locked Episode Bottom Sheet
        val lockedPrompt = uiState.lockedEpisodePrompt
        if (lockedPrompt != null) {
            val (story, episode) = lockedPrompt
            LockedEpisodeSheet(
                story = story,
                episode = episode,
                coinsBalance = uiState.preferences.coinsBalance,
                onDismiss = { viewModel.dismissLockedEpisodePrompt() },
                onUnlockWithCoins = { viewModel.unlockEpisodeWithCoins(story, episode) },
                onOpenPremiumTab = {
                    viewModel.dismissLockedEpisodePrompt()
                    viewModel.selectTab(MainTab.PREMIUM)
                },
                onOpenVipPasswordDialog = {
                    viewModel.dismissLockedEpisodePrompt()
                    viewModel.setVipDialogOpen(true)
                }
            )
        }

        // Notification Center Sheet
        if (uiState.isNotificationsSheetOpen) {
            NotificationCenterSheet(
                notifications = uiState.notifications,
                preferences = uiState.preferences,
                hasPermission = viewModel.hasNotificationPermission(),
                onRequestPermission = {
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                        notificationPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                    } else {
                        viewModel.sendTestPushNotification()
                    }
                },
                onSendTestPush = { viewModel.sendTestPushNotification() },
                onToggleNewEpisodes = { viewModel.updateNotificationPref(newEpisodes = it) },
                onToggleDailyReminder = { viewModel.updateNotificationPref(dailyReminder = it) },
                onToggleVipOffers = { viewModel.updateNotificationPref(vipOffers = it) },
                onNotificationClick = { item ->
                    viewModel.setNotificationsSheetOpen(false)
                    if (item.storyId != null) {
                        viewModel.openStoryDetail(item.storyId)
                    } else {
                        viewModel.selectTab(MainTab.PREMIUM)
                    }
                },
                onDismiss = { viewModel.setNotificationsSheetOpen(false) }
            )
        }

        // Secure Payment Gateway Checkout Sheet
        val checkoutTarget = uiState.checkoutTarget
        if (checkoutTarget != null) {
            PaymentCheckoutSheet(
                target = checkoutTarget,
                isProcessing = uiState.isCheckoutProcessing,
                errorMessage = uiState.checkoutError,
                isLiveGatewayConfigured = uiState.isLivePaymentGatewayConfigured,
                onDismiss = { viewModel.dismissCheckout() },
                onLaunchUpiApp = { viewModel.launchUpiAppCheckout(context, checkoutTarget) },
                onSubmitPayment = { req -> viewModel.submitPayment(req) }
            )
        }
    }
}

@Composable
private fun KathaBottomNavigationBar(
    selectedTab: MainTab,
    isVipActive: Boolean,
    onSelectTab: (MainTab) -> Unit
) {
    NavigationBar(
        containerColor = MidnightSurface,
        tonalElevation = 0.dp
    ) {
        val navItems = listOf(
            Triple(MainTab.HOME, "హోమ్", Icons.Filled.Home to Icons.Outlined.Home),
            Triple(MainTab.EXPLORE, "అన్వేషణ", Icons.Filled.Explore to Icons.Outlined.Explore),
            Triple(MainTab.LIBRARY, "లైబ్రరీ", Icons.Filled.LibraryMusic to Icons.Outlined.LibraryMusic),
            Triple(MainTab.PREMIUM, if (isVipActive) "VIP 👑" else "ప్రీమియం", Icons.Filled.WorkspacePremium to Icons.Outlined.WorkspacePremium)
        )
        navItems.forEach { (tab, label, icons) ->
            val selected = selectedTab == tab
            NavigationBarItem(
                selected = selected,
                onClick = { onSelectTab(tab) },
                icon = {
                    Icon(
                        imageVector = if (selected) icons.first else icons.second,
                        contentDescription = label
                    )
                },
                label = {
                    Text(
                        text = label,
                        style = MaterialTheme.typography.labelSmall
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = if (tab == MainTab.PREMIUM) RoyalGold else CrimsonPrimary,
                    selectedTextColor = if (tab == MainTab.PREMIUM) RoyalGold else CrimsonPrimary,
                    indicatorColor = ElevatedCardHighlight,
                    unselectedIconColor = TextMuted,
                    unselectedTextColor = TextMuted
                ),
                modifier = Modifier.testTag("nav_tab_${tab.name.lowercase()}")
            )
        }
    }
}
