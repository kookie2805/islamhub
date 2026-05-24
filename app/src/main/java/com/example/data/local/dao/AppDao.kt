package com.example.data.local.dao

import androidx.room.*
import com.example.data.local.entity.Bookmark
import com.example.data.local.entity.Note
import com.example.data.local.entity.Tracker
import kotlinx.coroutines.flow.Flow

@Dao
interface AppDao {

    // Bookmarks Operations
    @Query("SELECT * FROM bookmarks ORDER BY timestamp DESC")
    fun getAllBookmarks(): Flow<List<Bookmark>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBookmark(bookmark: Bookmark)

    @Delete
    suspend fun deleteBookmark(bookmark: Bookmark)

    @Query("DELETE FROM bookmarks WHERE surahNumber = :surahNum AND verseNumber = :verseNum")
    suspend fun deleteBookmarkByVerse(surahNum: Int, verseNum: Int)

    @Query("SELECT EXISTS(SELECT 1 FROM bookmarks WHERE surahNumber = :surahNum AND verseNumber = :verseNum)")
    fun isBookmarked(surahNum: Int, verseNum: Int): Flow<Boolean>


    // Daily Tracking Operations
    @Query("SELECT * FROM ibadah_trackers ORDER BY date DESC")
    fun getAllTrackers(): Flow<List<Tracker>>

    @Query("SELECT * FROM ibadah_trackers WHERE date = :date LIMIT 1")
    fun getTrackerForDate(date: String): Flow<Tracker?>

    @Query("SELECT * FROM ibadah_trackers WHERE date = :date LIMIT 1")
    suspend fun getTrackerForDateDirect(date: String): Tracker?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTracker(tracker: Tracker)


    // Notes Operations
    @Query("SELECT * FROM spiritual_notes ORDER BY timestamp DESC")
    fun getAllNotes(): Flow<List<Note>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNote(note: Note)

    @Delete
    suspend fun deleteNote(note: Note)

    @Query("DELETE FROM spiritual_notes WHERE id = :id")
    suspend fun deleteNoteById(id: Int)
}
