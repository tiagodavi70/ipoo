package edu.compose.ordemservico

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.WindowPlacement
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState

fun main() = application {
    val estado = rememberWindowState(placement = WindowPlacement.Maximized)
    Window(
        state = estado,
        onCloseRequest = ::exitApplication,
        title = "ordemservico",
    ) {
        App()
    }
}
