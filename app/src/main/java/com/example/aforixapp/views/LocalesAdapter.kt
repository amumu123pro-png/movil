package com.example.aforixapp.views

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.aforixapp.R
import com.example.aforixapp.services.Local

class LocalesAdapter(
    private val locales: List<Local>,
    private val onClick: (Local) -> Unit
) : RecyclerView.Adapter<LocalesAdapter.LocalViewHolder>() {

    inner class LocalViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvNombre: TextView = itemView.findViewById(R.id.tvNombre)
        val tvAforo: TextView = itemView.findViewById(R.id.tvAforo)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LocalViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_local, parent, false)
        return LocalViewHolder(view)
    }

    override fun onBindViewHolder(holder: LocalViewHolder, position: Int) {
        val local = locales[position]
        holder.tvNombre.text = local.nombreLocal
        holder.tvAforo.text = "Aforo: ${local.aforoActual}/${local.aforoMaximo}"
        holder.itemView.setOnClickListener { onClick(local) }
    }

    override fun getItemCount(): Int = locales.size
}
