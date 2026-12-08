package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface KathaDao {
    @Query("SELECT * FROM episode_states")
    fun observeAllEpisodeStates(): Flow<List<EpisodeStateEntity>>

    @Query("SELECT * FROM episode_states WHERE episodeId = :episodeId LIMIT 1")
    suspend fun getEpisodeState(episodeId: String): EpisodeStateEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertEpisodeState(state: EpisodeStateEntity)

    @Query("SELECT * FROM episode_states WHERE isDownloadedOffline = 1 ORDER BY lastPlayedAtMillis DESC")
    fun observeOfflineEpisodes(): Flow<List<EpisodeStateEntity>>

    @Query("SELECT * FROM episode_states WHERE lastPlayedAtMillis > 0 ORDER BY lastPlayedAtMillis DESC LIMIT 20")
    fun observeListeningHistory(): Flow<List<EpisodeStateEntity>>

    @Query("SELECT * FROM bookmarked_stories ORDER BY bookmarkedAtMillis DESC")
    fun observeBookmarks(): Flow<List<BookmarkedStoryEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addBookmark(bookmark: BookmarkedStoryEntity)

    @Query("DELETE FROM bookmarked_stories WHERE storyId = :storyId")
    suspend fun removeBookmark(storyId: String)

    @Query("SELECT * FROM transactions ORDER BY createdAtMillis DESC")
    fun observeTransactions(): Flow<List<TransactionEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTransaction(tx: TransactionEntity)
}
