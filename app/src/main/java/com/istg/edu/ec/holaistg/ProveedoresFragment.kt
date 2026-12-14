package com.istg.edu.ec.holaistg

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment

class ProveedoresFragment :
    Fragment(R.layout.fragment_proveedores) {

    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?
    ) {
        super.onViewCreated(view, savedInstanceState)

        val tvLista = view.findViewById<TextView>(R.id.tvLista)

        tvLista.text = Datos.proveedores.joinToString("\n") {
            "• $it"
        }

        Log.d("FRAG", "ProveedoresFragment: onViewCreated")
    }

    override fun onDestroyView() {
        Log.d("FRAG", "ProveedoresFragment: onDestroyView")
        super.onDestroyView()
    }
}
