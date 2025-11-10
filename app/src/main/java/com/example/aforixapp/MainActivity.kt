package com.example.aforixapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.aforixapp.ui.theme.AforixAppTheme

data class Local(
    val nombre: String,
    val direccion: String,
    val aforo: String,
    val apertura: String,
    val cierre: String
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AforixAppTheme {
                AforixApp()
            }
        }
    }
}

@Composable
fun AforixApp() {
    var pantalla by remember { mutableStateOf("menu") }
    val listaLocales = remember { mutableStateListOf<Local>() }

    when (pantalla) {
        "menu" -> MenuPrincipal(
            onRegistrar = { pantalla = "registrar" },
            onVerPanel = { pantalla = "panel" },
            onReporte = { pantalla = "reporte" }
        )

        "registrar" -> RegistrarLocalScreen(
            onGuardar = { local ->
                listaLocales.add(local)
                pantalla = "panel"
            },
            onCancelar = { pantalla = "menu" }
        )

        "panel" -> PanelDeLocalesScreen(
            locales = listaLocales,
            onNuevo = { pantalla = "registrar" },
            onVolver = { pantalla = "menu" }
        )

        "reporte" -> ReporteScreen(onVolver = { pantalla = "menu" })
    }
}

@Composable
fun MenuPrincipal(onRegistrar: () -> Unit, onVerPanel: () -> Unit, onReporte: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Bienvenido a Aforix", style = MaterialTheme.typography.headlineSmall)
        Spacer(Modifier.height(30.dp))
        Button(onClick = onRegistrar) { Text("Registrar Nuevo Local") }
        Spacer(Modifier.height(15.dp))
        Button(onClick = onVerPanel) { Text("Ver Panel") }
        Spacer(Modifier.height(15.dp))
        Button(onClick = onReporte) { Text("Reportes") }
    }
}

@Composable
fun RegistrarLocalScreen(onGuardar: (Local) -> Unit, onCancelar: () -> Unit) {
    var nombre by remember { mutableStateOf("") }
    var direccion by remember { mutableStateOf("") }
    var aforo by remember { mutableStateOf("") }
    var apertura by remember { mutableStateOf("") }
    var cierre by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text("Registrar Nuevo Local", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(16.dp))
        OutlinedTextField(value = nombre, onValueChange = { nombre = it }, label = { Text("Nombre") })
        OutlinedTextField(value = direccion, onValueChange = { direccion = it }, label = { Text("Dirección") })
        OutlinedTextField(value = aforo, onValueChange = { aforo = it }, label = { Text("Aforo Máximo") })
        OutlinedTextField(value = apertura, onValueChange = { apertura = it }, label = { Text("Hora Apertura") })
        OutlinedTextField(value = cierre, onValueChange = { cierre = it }, label = { Text("Hora Cierre") })
        Spacer(Modifier.height(16.dp))
        Row(
            horizontalArrangement = Arrangement.SpaceEvenly,
            modifier = Modifier.fillMaxWidth()
        ) {
            Button(onClick = {
                if (nombre.isNotEmpty()) {
                    onGuardar(Local(nombre, direccion, aforo, apertura, cierre))
                }
            }) {
                Text("Guardar")
            }
            Button(onClick = onCancelar) { Text("Cancelar") }
        }
    }
}

@Composable
fun PanelDeLocalesScreen(locales: List<Local>, onNuevo: () -> Unit, onVolver: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp)
    ) {
        Text("Panel de Locales", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(10.dp))
        if (locales.isEmpty()) {
            Text("No hay locales registrados")
        } else {
            locales.forEach {
                Text("${it.nombre} | ${it.direccion} | ${it.aforo} | ${it.apertura} - ${it.cierre}")
                Spacer(Modifier.height(8.dp))
            }
        }
        Spacer(Modifier.height(20.dp))
        Button(onClick = onNuevo, modifier = Modifier.fillMaxWidth()) { Text("Registrar Nuevo Local") }
        Spacer(Modifier.height(10.dp))
        Button(onClick = onVolver, modifier = Modifier.fillMaxWidth()) { Text("Volver al menú") }
    }
}

@Composable
fun ReporteScreen(onVolver: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Reporte Diario (en desarrollo)")
        Spacer(Modifier.height(20.dp))
        Button(onClick = onVolver) { Text("Volver al menú") }
    }
}
