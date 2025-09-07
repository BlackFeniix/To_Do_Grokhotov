package com.blackhito.ui.utils

import android.content.Context
import java.text.DateFormat
import java.text.SimpleDateFormat
import java.util.Date

class TimeUtils {
    companion object {
        fun formatTimestamp(
            context: Context,
            timestampMillis: Long,
            pattern: String? = null
        ): String {
            val date = Date(timestampMillis)
            return if (pattern != null) {
                val sdf = SimpleDateFormat(pattern, context.resources.configuration.locales[0])
                sdf.format(date)
            } else {
                val df: DateFormat = android.text.format.DateFormat.getTimeFormat(context)
                df.format(date)
            }
        }
    }
}
