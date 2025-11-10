package com.example.aforixapp.views

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.aforixapp.services.Local
import com.example.aforixapp.services.ApiService

@Composable
fun LocalesScreen(navController: NavHostController) {
    var locales by remember { mutableStateOf<List<Local>>(emptyList()) }
    var isLoading by remember { mutableStateOf(true) }

    LaunchedEffect(Unit) {
        ApiService.getLocales(
            onSuccess = {
                locales = it
                isLoading = false
            },
            onError = {
                isLoading = false
            }
        )
    }

    if (isLoading) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator()
        }
    } else {
        LazyColumn(modifier = Modifier.padding(16.dp)) {
            items(locales) { local ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp)
                        .clickable {
                            navController.navigate("detalle/${local.idLocal}")
                        },
                    elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = local.nombreLocal,
                            style = MaterialTheme.typography.titleLarge
                        )
                        Text(text = "Aforo: ${local.aforoActual} / ${local.aforoMaximo}")
                    }
                }
            }
        }
    }
}
