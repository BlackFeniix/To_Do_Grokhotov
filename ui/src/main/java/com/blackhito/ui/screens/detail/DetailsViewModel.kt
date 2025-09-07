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
    private val repository: IToDoRepository,   // репозиторий для работы с заметками
    savedStateHandle: SavedStateHandle         // доступ к параметрам навигации / сохранённого состояния
) : BaseViewModel<DetailsState, DetailsEvent, DetailsEffect>(
    initialState = DetailsState(
        isLoading = true,                     // начальное состояние загрузки
        note = Note()                          // пустая заметка по умолчанию
    ),
    reducer = DetailsReducer()                 // редьюсер для обработки событий и обновления состояния
) {
    init {
        // Получаем id заметки из SavedStateHandle, если открыта детальная страница
        val noteId = savedStateHandle.toRoute<Screen.DetailScreen>().noteId
        loadNoteById(noteId)  // загружаем заметку при инициализации
    }

    // Загрузка заметки по id
    fun loadNoteById(noteId: Long) {
        viewModelScope.launch {
            sendEvent(DetailsEvent.UpdateNoteLoading(true))  // показываем индикатор загрузки
            try {
                // Если id = 0, создаём новую заметку, иначе получаем из репозитория
                val note = if (noteId == 0L) Note() else repository.getNoteById(noteId)
                sendEvent(DetailsEvent.LoadNote(note))        // обновляем состояние с загруженной заметкой
            } catch (e: Exception) {
                sendEffect(DetailsEffect.ErrorOnNoteLoading) // эффект ошибки для UI
            } finally {
                sendEvent(DetailsEvent.UpdateNoteLoading(false)) // скрываем индикатор загрузки
            }
        }
    }

    // Сохранение заметки
    fun saveNote() {
        if (state.value.note.title.isEmpty()) {
            // Если название пустое — показываем ошибку через эффект
            sendEffect(DetailsEffect.ErrorOnNoteSave("Название пустое"))
        } else {
            val note = state.value.note
            viewModelScope.launch {
                try {
                    repository.insertNote(note)              // сохраняем заметку в репозитории
                    sendEffect(DetailsEffect.NoteSaved)     // эффект для уведомления UI (например, тост)
                } catch (e: Exception) {
                    sendEffect(DetailsEffect.ErrorOnNoteSave("Ошибка сохранения")) // эффект ошибки
                } finally {
                    sendEvent(DetailsEvent.UpdateNoteLoading(false)) // отключаем индикатор загрузки
                }
            }
        }
    }
}
