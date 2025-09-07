package com.blackhito.ui.screens.list.mvi

import androidx.compose.runtime.Immutable
import com.blackhito.domain.model.Note
import com.blackhito.domain.model.NoteStatus
import com.blackhito.ui.mvi.Reducer

@Immutable
sealed class ListEvent: Reducer.ViewEvent {
    data class LoadNotes(val notesList: List<Note>): ListEvent()
    data class UpdateNotesLoading(val isLoading: Boolean): ListEvent()
    data class ChangeFilter(val filterElement: NoteStatus) : ListEvent()
    data class DeleteNote(val noteId: Long): ListEvent()
}