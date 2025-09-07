package com.blackhito.ui.utils

import android.content.Context
import android.net.Uri
import java.io.File

fun Context.copyUriToFile(uri: Uri): File {
    val inputStream = contentResolver.openInputStream(uri)!!
    val file = File(filesDir, "attachment_${System.currentTimeMillis()}.jpg")
    inputStream.use { input -> file.outputStream().use { output -> input.copyTo(output) } }
    return file
}
