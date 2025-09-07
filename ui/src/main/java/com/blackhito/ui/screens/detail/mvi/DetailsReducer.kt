package com.blackhito.ui.screens.detail.mvi

import com.blackhito.ui.mvi.Reducer

class DetailsReducer : Reducer<DetailsState, DetailsEvent, DetailsEffect> {
    override fun reduce(
        previousState: DetailsState,
        event: DetailsEvent,
    ): Pair<DetailsState, DetailsEffect?> {
        return when (event) {
            is DetailsEvent.LoadNote -> {
                previousState.copy(isLoading = false, note = event.note) to null
            }

            is DetailsEvent.SaveNote -> {
                previousState.copy(note = event.note) to DetailsEffect.NoteSaved
            }

            is DetailsEvent.UpdateNoteLoading -> {
                previousState.copy(isLoading = event.isLoading) to null
            }

            is DetailsEvent.UpdateContent -> {
                previousState.copy(note = previousState.note.copy(content = event.content)) to null
            }

            is DetailsEvent.UpdateDueDate -> {
                previousState.copy(note = previousState.note.copy(timestamp = event.timestamp)) to null
            }

            is DetailsEvent.UpdateStatus -> {
                previousState.copy(note = previousState.note.copy(status = event.status)) to null
            }

            is DetailsEvent.UpdateTitle -> {
                previousState.copy(note = previousState.note.copy(title = event.title)) to null
            }

            is DetailsEvent.AddAttachment -> {
                val updatedNote = previousState.note.copy(
                    attachments = previousState.note.attachments + event.uri
                )
                previousState.copy(note = updatedNote) to null
            }

            is DetailsEvent.RemoveAttachment -> {
                val updatedNote = previousState.note.copy(
                    attachments = previousState.note.attachments - event.uri
                )
                previousState.copy(note = updatedNote) to null
            }
        }
    }
}
