package cat.exemple.pilotosf1.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration

@Composable
fun PilotosAdaptativaApp(viewModel: PilotosViewModel) {
    val pilotoSeleccionat = viewModel.pilotos.firstOrNull { it.numero == viewModel.numeroDetall }
    val pantallaAmpla = LocalConfiguration.current.screenWidthDp >= 600

    if (!pantallaAmpla && pilotoSeleccionat != null) {
        DetallScreen(piloto = pilotoSeleccionat, viewModel = viewModel)
    } else {
        Row(Modifier.fillMaxSize()) {
            PilotosScreen(
                viewModel = viewModel,
                modifier = if (pantallaAmpla) Modifier.weight(1f) else Modifier.fillMaxSize()
            )

            if (pantallaAmpla) {
                VerticalDivider()

                if (pilotoSeleccionat != null) {
                    DetallScreen(
                        piloto = pilotoSeleccionat,
                        viewModel = viewModel,
                        modifier = Modifier.weight(1.5f)
                    )
                } else {
                    Card(modifier = Modifier.weight(1.5f).fillMaxSize()) {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "Tria un piloto de la llista",
                                style = MaterialTheme.typography.titleLarge
                            )
                        }
                    }
                }
            }
        }
    }
}