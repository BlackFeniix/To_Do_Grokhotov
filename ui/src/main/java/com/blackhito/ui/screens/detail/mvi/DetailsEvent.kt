package com.blackhito.ui.screens.detail.mvi

import androidx.compose.runtime.Immutable
import com.blackhito.domain.model.Note
import com.blackhito.domain.model.NoteStatus
import com.blackhito.ui.mvi.Reducer

@Immutable
sealed class DetailsEvent : Reducer.ViewEvent {
    data class LoadNote(val note: Note) : DetailsEvent()
    data class SaveNote(val note: Note) : DetailsEvent()
    data class UpdateNoteLoading(val isLoading: Boolean) : DetailsEvent()
    data class UpdateTitle(val title: String) : DetailsEvent()
    data class UpdateContent(val content: String) : DetailsEvent()
    data class UpdateStatus(val status: NoteStatus) : DetailsEvent()
    data class UpdateDueDate(val timestamp: Long) : DetailsEvent()
    data class AddAttachment(val uri: String) : DetailsEvent()
    data class RemoveAttachment(val uri: String) : DetailsEvent()
}
