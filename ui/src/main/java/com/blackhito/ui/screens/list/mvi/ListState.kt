package com.blackhito.ui.screens.list.mvi

import androidx.compose.runtime.Immutable
import com.blackhito.domain.model.Note
import com.blackhito.domain.model.NoteStatus
import com.blackhito.ui.mvi.Reducer

@Immutable
data class ListState(
    val isLoading: Boolean,
    val allNotesList: List<Note>,
    val todos: List<Note>,
    val statusFilterSet: Set<NoteStatus>,
): Reducer.ViewState
