package com.example.aforixapp.views

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.aforixapp.R
import com.example.aforixapp.services.Local
import com.example.aforixapp.views.LocalesAdapter

class LocalesActivity : AppCompatActivity() {

    private lateinit var rvLocales: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_locales)

        rvLocales = findViewById(R.id.rvLocales)
        rvLocales.layoutManager = LinearLayoutManager(this)

        fetchLocales()
    }

    private fun fetchLocales() {
        // Lista de prueba, simula la respuesta de un backend
        val localesDePrueba = listOf(
            Local(1, 101, "Local A", 10, 50),
            Local(2, 102, "Local B", 20, 50),
            Local(3, 103, "Local C", 5, 30)
        )

        rvLocales.adapter = LocalesAdapter(localesDePrueba) { localSeleccionado ->
            Toast.makeText(
                this,
                "Seleccionaste: ${localSeleccionado.nombreLocal}",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}
