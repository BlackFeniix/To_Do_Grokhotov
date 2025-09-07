package com.blackhito.ui.components

import android.app.DatePickerDialog
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.blackhito.ui.theme.ToDoGrokhotovTheme
import com.blackhito.ui.utils.TimeUtils
import java.util.Calendar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DueDateSelector(
    initialTimestamp: Long,
    onDateChanged: (Long) -> Unit,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    val calendar = remember { Calendar.getInstance() }

    var selectedDate by remember { mutableLongStateOf(initialTimestamp) }

    val datePickerDialog = remember {
        DatePickerDialog(
            context,
            { _, year, month, dayOfMonth ->
                calendar.set(year, month, dayOfMonth)
                val newTime = calendar.timeInMillis
                selectedDate = newTime
                onDateChanged(newTime)
            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        )
    }

    OutlinedButton(
        onClick = { datePickerDialog.show() },
        modifier = modifier
    ) {
        Icon(
            imageVector = Icons.Default.DateRange,
            contentDescription = null
        )
        Spacer(Modifier.width(ToDoGrokhotovTheme.spacing.medium))
        Text(TimeUtils.formatTimestamp(context, selectedDate, "dd.MM.yyyy"))
    }
}