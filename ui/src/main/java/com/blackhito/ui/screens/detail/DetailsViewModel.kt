package com.blackhito.ui.screens.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.blackhito.domain.model.Note
import com.blackhito.domain.repository.IToDoRepository
import com.blackhito.ui.mvi.BaseViewModel
import com.blackhito.ui.navigation.Screen
import com.blackhito.ui.screens.detail.mvi.DetailsEffect
import com.blackhito.ui.screens.detail.mvi.DetailsEvent
import com.blackhito.ui.screens.detail.mvi.DetailsReducer
import com.blackhito.ui.screens.detail.mvi.DetailsState
import kotlinx.coroutines.launch

class DetailsViewModel(
    private val repository: IToDoRepository,
    savedStateHandle: SavedStateHandle
) : BaseViewModel<DetailsState, DetailsEvent, DetailsEffect>(
    initialState = DetailsState(
        isLoading = true,
        note = Note()
    ),
    reducer = DetailsReducer()
) {
    init {
        val noteId = savedStateHandle.toRoute<Screen.DetailScreen>().noteId
        loadNoteById(noteId)
    }

    fun loadNoteById(noteId: Long) {
        viewModelScope.launch {
            sendEvent(DetailsEvent.UpdateNoteLoading(true))
            try {
                val note = if (noteId == 0L) Note() else repository.getNoteById(noteId)
                sendEvent(DetailsEvent.LoadNote(note))
            } catch (e: Exception) {
                sendEffect(DetailsEffect.ErrorOnNoteLoading)
            } finally {
                sendEvent(DetailsEvent.UpdateNoteLoading(false))
            }
        }
    }

    fun saveNote() {
        if (state.value.note.title.isEmpty()) {
            sendEffect(DetailsEffect.ErrorOnNoteSave("Название пустое"))
        } else {
            val note = state.value.note
            viewModelScope.launch {
                try {
                    repository.insertNote(note)
                    sendEffect(DetailsEffect.NoteSaved) // эффект, чтобы UI показал тост
                } catch (e: Exception) {
                    sendEffect(DetailsEffect.ErrorOnNoteSave("Ошибка сохранения"))
                } finally {
                    sendEvent(DetailsEvent.UpdateNoteLoading(false))
                }
            }
        }
    }
}
