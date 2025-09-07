package com.blackhito.ui.screens.list

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.blackhito.domain.model.Note
import com.blackhito.domain.model.NoteStatus
import com.blackhito.ui.R
import com.blackhito.ui.navigation.TopBarViewState
import com.blackhito.ui.screens.list.mvi.ListEffect
import com.blackhito.ui.screens.list.mvi.ListEvent
import com.blackhito.ui.screens.list.mvi.ListState
import com.blackhito.ui.theme.ToDoGrokhotovTheme
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update
import org.koin.androidx.compose.koinViewModel

@Composable
fun ListScreen(
    topBarViewState: MutableStateFlow<TopBarViewState>,
    onNoteClick: (Long) -> Unit,
    onAddNewNote: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: ListViewModel = koinViewModel()
) {
    val context = LocalContext.current
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(state) {
        viewModel.effect.collect { effect ->
            when (effect) {
                is ListEffect.ShowToast -> {
                    Toast.makeText(context, effect.message, Toast.LENGTH_SHORT).show()
                }

                is ListEffect.NavigateToNoteDetail -> {
                    onNoteClick(effect.noteId)
                }
            }
        }
    }

    topBarViewState.update { topBarViewState ->
        topBarViewState.copy(
            isNavigationIconActive = false,
            actions = {},
            content = {
                Text(
                    modifier = Modifier.fillMaxWidth(),
                    text = stringResource(R.string.todo_list),
                    fontWeight = FontWeight.W500,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    textAlign = TextAlign.Center,
                )
            }
        )
    }

    ListScreenContent(
        modifier = modifier,
        listState = state,
        onNoteClick = viewModel::onNoteSelected,
        onDeleteNote = viewModel::deleteNote,
        onAddNewNote = onAddNewNote,
        onChangeFilter = viewModel::sendEvent,
    )
}

@Composable
private fun ListScreenContent(
    onNoteClick: (Long) -> Unit,
    onAddNewNote: () -> Unit,
    onDeleteNote: (Note) -> Unit,
    onChangeFilter: (ListEvent.ChangeFilter) -> Unit,
    listState: ListState,
    modifier: Modifier = Modifier
) {
    Box(modifier = modifier.fillMaxSize()) {
        Column(modifier = Modifier.fillMaxSize()) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                NoteStatus.entries.forEach { status ->
                    FilterChip(
                        selected = status in listState.statusFilterSet,
                        onClick = {
                            onChangeFilter(ListEvent.ChangeFilter(status))
                        },
                        label = { Text(status.label) }
                    )
                }
            }

            LazyVerticalStaggeredGrid(
                columns = StaggeredGridCells.Adaptive(minSize = 120.dp),
                verticalItemSpacing = ToDoGrokhotovTheme.spacing.medium,
                horizontalArrangement = Arrangement.spacedBy(ToDoGrokhotovTheme.spacing.medium),
                contentPadding = PaddingValues(ToDoGrokhotovTheme.spacing.extraLarge),
            ) {
                items(listState.todos) {
                    NoteCardStripe(
                        note = it,
                        onClick = { onNoteClick(it.id) },
                        onDelete = { onDeleteNote(it) }
                    )
                }
            }
        }

        if (listState.isLoading) {
            CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
        }

        if (!listState.isLoading && listState.todos.isEmpty()) {
            Text(
                modifier = Modifier.align(Alignment.Center),
                text = stringResource(R.string.note_list_is_empty)
            )
        }

        FloatingActionButton(
            onClick = onAddNewNote,
            shape = FloatingActionButtonDefaults.largeShape,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(ToDoGrokhotovTheme.spacing.large)
        ) {
            Icon(
                Icons.Filled.Add,
                contentDescription = stringResource(R.string.add_note_description)
            )
        }
    }
}

@Preview(showSystemUi = true)
@Composable
private fun ListScreenPreview() {
    ToDoGrokhotovTheme {
        ListScreenContent(
            onNoteClick = {},
            onAddNewNote = {},
            onDeleteNote = {},
            onChangeFilter = {},
            ListState(
                isLoading = false, todos = listOf(
                    Note(
                        id = 1409,
                        title = "vivendo",
                        content = "ea",
                        timestamp = 4618,
                        status = NoteStatus.IN_PROGRESS
                    )
                ),
                allNotesList = listOf(),
                statusFilterSet = emptySet()
            )
        )
    }
}
