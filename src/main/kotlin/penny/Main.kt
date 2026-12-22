package penny

import androidx.compose.runtime.remember
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState
import penny.ui.App

fun main() = application {
    val store = remember { ExpenseStore(sampleExpenses()) }
    Window(
        onCloseRequest = ::exitApplication,
        title = "Penny",
        state = rememberWindowState(size = DpSize(1000.dp, 720.dp)),
    ) {
        App(store)
    }
}
