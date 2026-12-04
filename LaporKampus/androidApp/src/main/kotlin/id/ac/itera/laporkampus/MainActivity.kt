package id.ac.itera.laporkampus

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import id.ac.itera.laporkampus.data.DriverFactory
import id.ac.itera.laporkampus.ui.FotoBukti

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        setContent {
            App(
                DriverFactory(applicationContext),
                slotFoto = { FotoBukti() },
                kunciGemini = BuildConfig.GEMINI_API_KEY
            )
        }
    }
}

@Preview
@Composable
fun AppAndroidPreview() {
    App(DriverFactory(LocalContext.current))
}