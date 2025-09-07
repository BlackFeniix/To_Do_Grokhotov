package com.blackhito.ui.screens.list

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.Card
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.blackhito.domain.model.Note
import com.blackhito.domain.model.NoteStatus
import com.blackhito.ui.theme.ToDoGrokhotovTheme

@Composable
fun NoteCardStripe(
    note: Note,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {},
    onDelete: () -> Unit = {}
) {
    var expanded by remember { mutableStateOf(false) }

    val statusColor = when (note.status) {
        NoteStatus.IN_PROGRESS -> Color(0xFF1976D2)
        NoteStatus.DONE -> Color(0xFF2E7D32)
        NoteStatus.INACTIVE -> Color(0xFF9E9E9E)
    }

    Card(
        modifier = modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Min)
            .animateContentSize()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(ToDoGrokhotovTheme.spacing.large)
    ) {
        Row {
            Box(modifier = Modifier
                .width(ToDoGrokhotovTheme.spacing.medium)
                .fillMaxHeight()
                .background(statusColor)
            )

            Spacer(Modifier.width(ToDoGrokhotovTheme.spacing.large))

            Column(modifier = Modifier
                .padding(vertical = ToDoGrokhotovTheme.spacing.large)
                .weight(1f)
            ) {
                Text(note.title, style = MaterialTheme.typography.titleMedium, maxLines = 1, overflow = TextOverflow.Ellipsis)
                Spacer(Modifier.height(ToDoGrokhotovTheme.spacing.medium))
                Text(note.content, style = MaterialTheme.typography.bodySmall, maxLines = 2, overflow = TextOverflow.Ellipsis)
            }

            Box {
                IconButton(onClick = { expanded = true }) {
                    Icon(Icons.Default.MoreVert, contentDescription = "Menu")
                }
                DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                    DropdownMenuItem(text = { Text("Удалить") }, onClick = { expanded = false; onDelete() })
                }
            }
        }
    }
}

@Preview(showSystemUi = true)
@Composable
private fun NoteCardStripePreview() {
    ToDoGrokhotovTheme {
        NoteCardStripe(note = Note(
            id = 1,
            title = "Title",
            content = "Content",
            status = NoteStatus.IN_PROGRESS,
            timestamp = System.currentTimeMillis()
        ),)
    }
}