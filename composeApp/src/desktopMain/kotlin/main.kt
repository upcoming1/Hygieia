import com.jetbrains.kmpapp.App // Import the App from commonMain
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import com.jetbrains.kmpapp.App
import com.jetbrains.kmpapp.dataModule
import com.jetbrains.kmpapp.viewModelModule
import org.koin.core.context.startKoin
fun main() {
    startKoin {
        // You need to include all modules required for the app to function
        // Based on the 'KMP-App-Template', it usually looks like this:
        modules(dataModule, viewModelModule)
    }

    application {
        Window(onCloseRequest = ::exitApplication, title = "KMP App") {
            App()
        }
    }
}