package com.example.quickrevision.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface QuickLinkDao {

    @Query("SELECT * FROM links WHERE subcategoryId = :subcategoryId ORDER BY title")
    fun observeForSubcategory(subcategoryId: Long): Flow<List<QuickLink>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(link: QuickLink): Long

    @Update
    suspend fun update(link: QuickLink)

    @Delete
    suspend fun delete(link: QuickLink)
}