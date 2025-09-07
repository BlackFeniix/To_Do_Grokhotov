package com.blackhito.data.dataSource.room

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.blackhito.domain.model.NoteStatus
import kotlinx.coroutines.flow.Flow

@Dao
interface NoteDao {
    @Query("SELECT * FROM notes")
    fun getAllNotesAsFlow(): Flow<List<NoteEntity>>

    @Query("SELECT * FROM notes WHERE status = :status")
    suspend fun getNotesByStatus(status: NoteStatus): List<NoteEntity>

    @Query("SELECT * FROM notes WHERE status = :status")
    fun getNotesByStatusAsFlow(status: NoteStatus): Flow<List<NoteEntity>>

    @Query("SELECT * FROM notes WHERE id = :id")
    suspend fun getNoteById(id: Long): NoteEntity

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNote(note: NoteEntity)

    @Delete
    suspend fun deleteNote(note: NoteEntity)
}