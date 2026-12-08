package com.example.data.local

import kotlinx.coroutines.flow.Flow

class KathaRepository(
    private val dao: KathaDao,
    private val prefsRepo: UserPreferencesRepository
) {
    val userPreferences: Flow<UserPreferences> = prefsRepo.preferencesFlow
    val allEpisodeStates: Flow<List<EpisodeStateEntity>> = dao.observeAllEpisodeStates()
    val offlineEpisodes: Flow<List<EpisodeStateEntity>> = dao.observeOfflineEpisodes()
    val listeningHistory: Flow<List<EpisodeStateEntity>> = dao.observeListeningHistory()
    val bookmarks: Flow<List<BookmarkedStoryEntity>> = dao.observeBookmarks()
    val transactions: Flow<List<TransactionEntity>> = dao.observeTransactions()

    suspend fun getEpisodeState(episodeId: String): EpisodeStateEntity? =
        dao.getEpisodeState(episodeId)

    suspend fun markEpisodeUnlockedWithCoins(storyId: String, episodeId: String, cost: Int): Boolean {
        val spent = prefsRepo.spendCoins(cost)
        if (!spent) return false
        val existing = dao.getEpisodeState(episodeId) ?: EpisodeStateEntity(
            episodeId = episodeId,
            storyId = storyId
        )
        dao.upsertEpisodeState(existing.copy(isUnlockedWithCoins = true))
        return true
    }

    suspend fun updatePlaybackProgress(
        storyId: String,
        episodeId: String,
        positionSeconds: Int,
        completed: Boolean
    ) {
        val existing = dao.getEpisodeState(episodeId) ?: EpisodeStateEntity(
            episodeId = episodeId,
            storyId = storyId
        )
        dao.upsertEpisodeState(
            existing.copy(
                lastPositionSeconds = positionSeconds,
                isCompleted = completed || existing.isCompleted,
                lastPlayedAtMillis = System.currentTimeMillis()
            )
        )
    }

    suspend fun markEpisodeDownloaded(
        storyId: String,
        episodeId: String,
        filePath: String,
        sizeBytes: Long
    ) {
        val existing = dao.getEpisodeState(episodeId) ?: EpisodeStateEntity(
            episodeId = episodeId,
            storyId = storyId
        )
        dao.upsertEpisodeState(
            existing.copy(
                isDownloadedOffline = true,
                offlineFilePath = filePath,
                offlineFileSizeBytes = sizeBytes
            )
        )
    }

    suspend fun removeOfflineDownload(episodeId: String) {
        val existing = dao.getEpisodeState(episodeId) ?: return
        dao.upsertEpisodeState(
            existing.copy(
                isDownloadedOffline = false,
                offlineFilePath = null,
                offlineFileSizeBytes = 0L
            )
        )
    }

    suspend fun toggleBookmark(storyId: String, currentlyBookmarked: Boolean) {
        if (currentlyBookmarked) {
            dao.removeBookmark(storyId)
        } else {
            dao.addBookmark(BookmarkedStoryEntity(storyId = storyId))
        }
    }

    suspend fun setVipPasswordUnlocked(unlocked: Boolean) {
        prefsRepo.setVipPasswordUnlocked(unlocked)
    }

    suspend fun activateSubscription(planTitle: String, durationDays: Int) {
        prefsRepo.activateSubscription(planTitle, durationDays)
    }

    suspend fun addCoins(coins: Int) {
        prefsRepo.addCoins(coins)
    }

    suspend fun recordTransaction(tx: TransactionEntity) {
        dao.insertTransaction(tx)
    }

    suspend fun updateNotificationSettings(
        newEpisodes: Boolean? = null,
        dailyReminder: Boolean? = null,
        vipOffers: Boolean? = null
    ) {
        prefsRepo.updateNotificationSettings(newEpisodes, dailyReminder, vipOffers)
    }
}
