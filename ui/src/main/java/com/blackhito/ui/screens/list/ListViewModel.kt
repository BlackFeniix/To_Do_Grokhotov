package com.blackhito.ui.screens.list

import androidx.lifecycle.viewModelScope
import com.blackhito.domain.model.Note
import com.blackhito.domain.model.NoteStatus
import com.blackhito.domain.repository.IToDoRepository
import com.blackhito.ui.mvi.BaseViewModel
import com.blackhito.ui.screens.list.mvi.ListEffect
import com.blackhito.ui.screens.list.mvi.ListEvent
import com.blackhito.ui.screens.list.mvi.ListReducer
import com.blackhito.ui.screens.list.mvi.ListState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.launch

class ListViewModel(private val repository: IToDoRepository) :
    BaseViewModel<ListState, ListEvent, ListEffect>(
        initialState = ListState(
            isLoading = true,
            todos = emptyList(),
            allNotesList = emptyList(),
            statusFilterSet = emptySet(),
        ),
        reducer = ListReducer(),
    ) {

    // Наблюдение за списком заметок
    private fun observeNotes() {
        viewModelScope.launch {
            repository.getAllNotesAsFlow()
                .onStart { sendEvent(ListEvent.UpdateNotesLoading(true)) }
                .catch { throwable ->
                    sendEvent(ListEvent.UpdateNotesLoading(false))
                    sendEffect(ListEffect.ShowToast(throwable.message ?: "Unknown error"))
                }
                .collect { notes ->
                    sendEvent(ListEvent.LoadNotes(notes))
                    sendEvent(ListEvent.UpdateNotesLoading(false))
                }
        }
    }

    // Навигация к деталям заметки
    fun onNoteSelected(noteId: Long) {
        sendEffect(ListEffect.NavigateToNoteDetail(noteId))
    }

    // Удаление заметки
    fun deleteNote(note: Note) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                repository.deleteNote(note)
                sendEventForEffect(ListEvent.DeleteNote(note.id))
            } catch (e: Exception) {
                sendEffect(ListEffect.ShowToast("Ошибка удаления"))
            }
        }
    }

    init {
        observeNotes()
    }
}
