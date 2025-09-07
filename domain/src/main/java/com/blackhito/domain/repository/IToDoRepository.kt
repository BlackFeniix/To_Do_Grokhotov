package com.blackhito.domain.repository

import com.blackhito.domain.model.Note
import kotlinx.coroutines.flow.Flow

interface IToDoRepository {
    fun getAllNotesAsFlow(): Flow<List<Note>>

    suspend fun insertNote(note: Note)

    suspend fun getNoteById(id: Long): Note

    suspend fun deleteNote(note: Note)
}
