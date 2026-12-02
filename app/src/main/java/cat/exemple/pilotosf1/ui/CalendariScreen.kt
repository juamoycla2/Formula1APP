package cat.exemple.pilotosf1.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import cat.exemple.pilotosf1.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CalendariScreen(viewModel: PilotosViewModel) {
    val carreres = listOf(
        "8 de març" to "Austràlia",
        "15 de març" to "Xina",
        "29 de març" to "Japó",
        "3 de maig" to "Miami",
        "24 de maig" to "Canadà",
        "7 de juny" to "Mònaco",
        "14 de juny" to "Barcelona",
        "28 de juny" to "Àustria",
        "6 de setembre" to "Monza",
        "13 de setembre" to "Madrid",
        "29 de novembre" to "Qatar",
        "6 de desembre" to "Abu Dhabi"
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Calendari 2026", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { viewModel.tancarCalendari() }) {
                        Icon(
                            painter = painterResource(R.drawable.ic_arrow_back),
                            contentDescription = "Tornar"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFFE10600),
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                )
            )
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(innerPadding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(carreres) { (data, nom) ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = "$data · $nom",
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }
        }
    }
}