package com.blackhito.ui.components

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.blackhito.ui.R
import com.blackhito.ui.theme.ToDoGrokhotovTheme
import com.blackhito.ui.utils.copyUriToFile
import java.io.File

@Composable
fun PhotoSelector(
    photoList: List<String>,
    onAddAttachmentClick: (String) -> Unit,
    onRemoveAttachmentClick: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri: Uri? ->
        uri?.let {
            val file = context.copyUriToFile(it)
            onAddAttachmentClick(file.absolutePath)
        }
    }

    Column(modifier = modifier) {
        Button(
            modifier = modifier.fillMaxWidth(),
            onClick = { launcher.launch(PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)) }) {
            Text(stringResource(R.string.add_photo))
        }
        FlowRow(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
            photoList.forEach { uri ->
                Box(modifier = Modifier.padding(ToDoGrokhotovTheme.spacing.large)) {
                    AsyncImage(
                        model = File(uri),
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(120.dp)
                            .clickable(onClick = {
                                onRemoveAttachmentClick(uri)
                            })
                    )
                }
            }
        }
    }
}
