package com.blackhito.data.dataSource.room

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.blackhito.domain.model.NoteStatus

@Entity(tableName = "notes")
data class NoteEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
    val title: String,
    val content: String,
    val timestamp: Long,
    val status: NoteStatus,
    val attachments: List<String>,
)
