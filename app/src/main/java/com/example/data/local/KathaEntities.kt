package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "episode_states")
data class EpisodeStateEntity(
    @PrimaryKey val episodeId: String,
    val storyId: String,
    val isUnlockedWithCoins: Boolean = false,
    val isDownloadedOffline: Boolean = false,
    val offlineFilePath: String? = null,
    val offlineFileSizeBytes: Long = 0L,
    val lastPositionSeconds: Int = 0,
    val isCompleted: Boolean = false,
    val lastPlayedAtMillis: Long = 0L
)

@Entity(tableName = "bookmarked_stories")
data class BookmarkedStoryEntity(
    @PrimaryKey val storyId: String,
    val bookmarkedAtMillis: Long = System.currentTimeMillis()
)

@Entity(tableName = "transactions")
data class TransactionEntity(
    @PrimaryKey val transactionId: String,
    val title: String,
    val amountInr: Int,
    val paymentMethod: String,
    val maskedInstrument: String,
    val status: String,
    val createdAtMillis: Long = System.currentTimeMillis()
)
