package com.tecsup.lab14

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tecsup.lab14.ui.theme.Lab14Theme

// Segunda vista de la app: se puede abrir desde el widget
class PerfilActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Lab14Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    PantallaPerfil(
                        modifier = Modifier.padding(innerPadding),
                        onVolver = { finish() }
                    )
                }
            }
        }
    }
}

@Composable
fun PantallaPerfil(modifier: Modifier = Modifier, onVolver: () -> Unit) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Box(
            modifier = Modifier
                .size(96.dp)
                .background(MaterialTheme.colorScheme.primaryContainer, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text("BT", fontSize = 32.sp, color = MaterialTheme.colorScheme.onPrimaryContainer)
        }
        Text("Mi perfil", style = MaterialTheme.typography.headlineMedium)
        Text("Esta pantalla se abre directamente desde el widget.")
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text("Curso: Programación en Móviles", style = MaterialTheme.typography.bodyLarge)
                Text("Laboratorio 14: Widgets con Glance", style = MaterialTheme.typography.bodyLarge)
            }
        }
        OutlinedButton(onClick = onVolver) {
            Text("Volver")
        }
    }
}