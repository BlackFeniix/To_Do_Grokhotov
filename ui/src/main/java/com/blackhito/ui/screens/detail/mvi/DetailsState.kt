package com.blackhito.ui.screens.detail.mvi

import androidx.compose.runtime.Immutable
import com.blackhito.domain.model.Note
import com.blackhito.ui.mvi.Reducer

@Immutable
data class DetailsState(
    val isLoading: Boolean,
    val note: Note,
) : Reducer.ViewState
