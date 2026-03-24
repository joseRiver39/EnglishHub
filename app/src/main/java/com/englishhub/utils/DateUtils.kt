package com.englishhub.utils

import java.text.SimpleDateFormat
import java.util.*

object DateUtils {
    fun getCurrentTimestamp(): Long = System.currentTimeMillis()

    fun formatTimestamp(timestamp: Long, pattern: String = "dd/MM/yyyy HH:mm"): String {
        val sdf = SimpleDateFormat(pattern, Locale.getDefault())
        return sdf.format(Date(timestamp))
    }
}
