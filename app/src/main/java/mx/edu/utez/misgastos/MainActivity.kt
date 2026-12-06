package mx.edu.utez.misgastos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import mx.edu.utez.misgastos.ui.screens.GastosScreen
import mx.edu.utez.misgastos.ui.theme.MisGastosTheme
import mx.edu.utez.misgastos.viewmodel.GastosViewModel

/** Punto de entrada: solo conecta el tema, el ViewModel y la pantalla principal. */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MisGastosTheme {
                val viewModel: GastosViewModel = viewModel()
                GastosScreen(viewModel = viewModel)
            }
        }
    }
}
