package com.blackhito.ui.screens.detail.mvi

import androidx.compose.runtime.Immutable
import com.blackhito.ui.mvi.Reducer

@Immutable
sealed class DetailsEffect : Reducer.ViewEffect {
    data object NoteSaved : DetailsEffect()
    data class ErrorOnNoteSave(val message: String) : DetailsEffect()
    data object ErrorOnNoteLoading : DetailsEffect()
}