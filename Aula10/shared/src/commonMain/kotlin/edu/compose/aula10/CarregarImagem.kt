package edu.compose.aula10

import androidx.compose.foundation.Image
import androidx.compose.runtime.*
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.size
import androidx.compose.ui.graphics.painter.BitmapPainter
import androidx.compose.ui.window.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.toComposeImageBitmap
import org.jetbrains.skia.Image as SkiaImage
import java.io.File

@Composable
fun CarregarImagem(caminho: String) {
    val bitmap = remember {
        SkiaImage.makeFromEncoded(
            File(caminho).readBytes()
        ).toComposeImageBitmap()
    }

    Image(
        bitmap = bitmap,
        contentDescription = "Photo",
        modifier = Modifier.size(200.dp)
    )
}