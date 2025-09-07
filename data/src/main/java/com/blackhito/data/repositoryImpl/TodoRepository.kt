package com.blackhito.data.repositoryImpl

import com.blackhito.data.dataSource.room.NoteDao
import com.blackhito.data.mappers.NoteEntityToNoteMapper
import com.blackhito.data.mappers.NoteToNoteEntityMapper
import com.blackhito.domain.model.Note
import com.blackhito.domain.repository.IToDoRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class TodoRepository(private val noteDao: NoteDao) : IToDoRepository {
    override fun getAllNotesAsFlow(): Flow<List<Note>> {
        return noteDao.getAllNotesAsFlow()
            .map { list ->
                list.map {
                    NoteEntityToNoteMapper.mapFrom(it)
                }
            }
    }

    override suspend fun insertNote(note: Note) {
        noteDao.insertNote(NoteToNoteEntityMapper.mapFrom(note))
    }

    override suspend fun getNoteById(id: Long): Note {
        return NoteEntityToNoteMapper.mapFrom(noteDao.getNoteById(id))
    }

    override suspend fun deleteNote(note: Note) {
        noteDao.deleteNote(NoteToNoteEntityMapper.mapFrom(note))
    }
}
