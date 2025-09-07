package com.blackhito.ui.screens.list.mvi

import androidx.compose.runtime.Immutable
import com.blackhito.ui.mvi.Reducer

@Immutable
sealed class ListEffect : Reducer.ViewEffect {
    data class NavigateToNoteDetail(val noteId: Long) : ListEffect()
    data class ShowToast(val message: String) : ListEffect()
}
