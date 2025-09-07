package com.blackhito.ui.screens.list.mvi

import com.blackhito.domain.model.Note
import com.blackhito.domain.model.NoteStatus
import com.blackhito.ui.mvi.Reducer
import com.blackhito.ui.screens.list.mvi.ListEffect.ShowToast

class ListReducer : Reducer<ListState, ListEvent, ListEffect> {
    override fun reduce(
        previousState: ListState,
        event: ListEvent
    ): Pair<ListState, ListEffect?> {
        return when (event) {
            is ListEvent.UpdateNotesLoading -> {
                previousState.copy(isLoading = event.isLoading) to null
            }

            is ListEvent.LoadNotes -> {
                val filterSet = previousState.statusFilterSet
                previousState.copy(
                    allNotesList = event.notesList,
                    todos = filterNotes(event.notesList, filterSet)
                ) to null
            }

            is ListEvent.DeleteNote -> {
                previousState to ShowToast("Заметка удалена")
            }

            is ListEvent.ChangeFilter -> {
                val currentSet = previousState.statusFilterSet
                val newSet = currentSet.toMutableSet()
                if (newSet.contains(event.filterElement)) {
                    newSet.remove(event.filterElement)
                } else {
                    newSet.add(event.filterElement)
                }
                previousState.copy(
                    statusFilterSet = newSet,
                    todos = filterNotes(notes = previousState.allNotesList, newSet)
                ) to null
            }
        }
    }

    private fun filterNotes(notes: List<Note>, statuses: Set<NoteStatus>): List<Note> {
        return if (statuses.isEmpty()) notes else notes.filter { it.status in statuses }
    }
}