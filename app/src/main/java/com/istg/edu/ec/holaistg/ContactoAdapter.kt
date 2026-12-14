package com.istg.edu.ec.holaistg

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ContactoAdapter(
    private val datos: List<Contacto>,
    private val alTocar: (Contacto) -> Unit,
    private val alMantener: (Contacto) -> Unit
) : RecyclerView.Adapter<ContactoAdapter.VH>() {

    // ViewHolder: guarda las vistas de cada contacto
    class VH(v: View) : RecyclerView.ViewHolder(v) {

        val nombre: TextView = v.findViewById(R.id.tvNombre)
        val telefono: TextView = v.findViewById(R.id.tvTelefono)
    }

    // Crea la estructura visual de cada elemento
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): VH {

        val v = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_contacto, parent, false)

        return VH(v)
    }

    // Coloca los datos en cada contacto
    override fun onBindViewHolder(
        holder: VH,
        position: Int
    ) {

        val c = datos[position]

        holder.nombre.text = c.nombre
        holder.telefono.text = c.telefono

        // Detecta cuando el usuario toca un contacto
        holder.itemView.setOnClickListener {
            alTocar(c)
        }

        // Detecta cuando el usuario mantiene presionado
        holder.itemView.setOnLongClickListener {
            alMantener(c)
            true
        }
    }

    // Devuelve la cantidad de contactos
    override fun getItemCount(): Int {
        return datos.size
    }
}
