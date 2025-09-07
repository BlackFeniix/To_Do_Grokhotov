package com.blackhito.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import com.blackhito.domain.model.NoteStatus
import com.blackhito.ui.theme.ToDoGrokhotovTheme

@Composable
fun StatusSelector(
    selectedStatus: NoteStatus,
    onStatusSelected: (NoteStatus) -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(ToDoGrokhotovTheme.spacing.medium)
    ) {
        NoteStatus.entries.forEach { status ->
            FilterChip(
                selected = status == selectedStatus,
                onClick = { onStatusSelected(status) },
                label = {
                    Text(
                        modifier = Modifier.fillMaxWidth(),
                        text = status.label,
                        textAlign = TextAlign.Center,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                },
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Preview(showSystemUi = true)
@Composable
private fun StatusSelectorPreview() {
    ToDoGrokhotovTheme {
        StatusSelector(selectedStatus = NoteStatus.IN_PROGRESS, onStatusSelected = {})
    }
}
