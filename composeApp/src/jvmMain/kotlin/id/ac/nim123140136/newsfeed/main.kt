package id.ac.nim123140136.newsfeed

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "NewsFeedSimulator",
    ) {
        App()
    }
}