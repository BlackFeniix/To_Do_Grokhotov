package com.blackhito.ui.screens.detail

import android.widget.Toast
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.blackhito.domain.model.Note
import com.blackhito.domain.model.NoteStatus
import com.blackhito.ui.R
import com.blackhito.ui.components.DueDateSelector
import com.blackhito.ui.components.PhotoSelector
import com.blackhito.ui.components.StatusSelector
import com.blackhito.ui.navigation.TopBarViewState
import com.blackhito.ui.screens.detail.mvi.DetailsEffect
import com.blackhito.ui.screens.detail.mvi.DetailsEvent
import com.blackhito.ui.screens.detail.mvi.DetailsState
import com.blackhito.ui.theme.ToDoGrokhotovTheme
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update
import org.koin.androidx.compose.koinViewModel
import java.io.File

@Composable
fun DetailScreen(
    topBarViewState: MutableStateFlow<TopBarViewState>,
    onBack: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: DetailsViewModel = koinViewModel(),
) {
    val context = LocalContext.current
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(state) {
        viewModel.effect.collect { effect ->
            when (effect) {
                is DetailsEffect.NoteSaved -> {
                    Toast.makeText(
                        context,
                        context.getString(R.string.note_saved),
                        Toast.LENGTH_SHORT
                    ).show()
                    onBack()
                }

                is DetailsEffect.ErrorOnNoteSave -> {
                    Toast.makeText(context, effect.message, Toast.LENGTH_SHORT).show()
                }

                DetailsEffect.ErrorOnNoteLoading -> {
                    Toast.makeText(
                        context,
                        context.getString(R.string.error_on_load_note), Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }
    }

    topBarViewState.update { topBarViewState ->
        topBarViewState.copy(
            isVisible = true,
            isNavigationIconActive = true,
            content = {
                Text(
                    modifier = Modifier.fillMaxWidth(),
                    text = stringResource(R.string.note),
                    fontWeight = FontWeight.W500,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    textAlign = TextAlign.Center,
                )
            },
            actions = {
                IconButton(onClick = { viewModel.saveNote() }) {
                    Icon(
                        imageVector = Icons.Default.Check,
                        contentDescription = stringResource(id = R.string.save_note_description)
                    )
                }
            })
    }

    DetailScreenContent(
        state = state,
        sendEvent = viewModel::sendEvent,
        modifier = modifier,
    )
}

@Composable
private fun DetailScreenContent(
    sendEvent: (DetailsEvent) -> Unit,
    state: DetailsState,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.padding(ToDoGrokhotovTheme.spacing.medium)) {
        OutlinedTextField(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = ToDoGrokhotovTheme.spacing.medium),
            value = state.note.title,
            onValueChange = { sendEvent(DetailsEvent.UpdateTitle(it)) },
            placeholder = { Text(stringResource(R.string.note_title)) },
            maxLines = 1
        )
        OutlinedTextField(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = ToDoGrokhotovTheme.spacing.medium),
            value = state.note.content,
            onValueChange = { sendEvent(DetailsEvent.UpdateContent(it)) },
            placeholder = { Text(stringResource(R.string.note_description_optional)) })

        Text(text = stringResource(R.string.status))
        StatusSelector(
            selectedStatus = state.note.status,
            onStatusSelected = { sendEvent(DetailsEvent.UpdateStatus(it)) })

        Text(text = stringResource(R.string.date_in_note))
        DueDateSelector(
            modifier = Modifier
                .fillMaxWidth(),
            initialTimestamp = if (state.note.timestamp == 0L) {
                System.currentTimeMillis()
            } else
                state.note.timestamp,
            onDateChanged = { sendEvent(DetailsEvent.UpdateDueDate(it)) }
        )

        PhotoSelector(
            modifier = Modifier.fillMaxWidth(),
            photoList = state.note.attachments,
            onAddAttachmentClick = { uri ->
                sendEvent(DetailsEvent.AddAttachment(uri))
            },
            onRemoveAttachmentClick = { uri ->
                sendEvent(DetailsEvent.RemoveAttachment(uri))
            }
        )
    }
}

@Preview(showSystemUi = true)
@Composable
private fun DetailScreenPreview() {
    ToDoGrokhotovTheme {
        DetailScreenContent(
            state = DetailsState(
                note = Note(
                    id = 6014,
                    title = "",
                    content = "",
                    timestamp = 608000000007,
                    status = NoteStatus.IN_PROGRESS
                ), isLoading = false
            ),
            sendEvent = {},
        )
    }
}
