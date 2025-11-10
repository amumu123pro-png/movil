package com.example.aforixapp.services

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) : SQLiteOpenHelper(context, "aforix.db", null, 1) {
    override fun onCreate(db: SQLiteDatabase?) {
        // Crear tablas iniciales
    }

    override fun onUpgrade(db: SQLiteDatabase?, oldVersion: Int, newVersion: Int) {
        // Actualizar esquema
    }
}
