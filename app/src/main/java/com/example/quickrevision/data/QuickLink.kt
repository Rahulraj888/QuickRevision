package com.example.quickrevision.data

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.ForeignKey.Companion.CASCADE
import androidx.room.Index
import androidx.room.PrimaryKey


@Entity(
    tableName = "links",
    foreignKeys = [
        ForeignKey(
            entity = Subcategory::class,
            parentColumns = ["id"],
            childColumns = ["subcategoryId"],
            onDelete = CASCADE
        )
        ],
    indices = [Index("subcategoryId")]
)
data class QuickLink(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val subcategoryId: Long,
    val title: String,
    val url: String
)