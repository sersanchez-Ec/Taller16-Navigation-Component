package com.istg.edu.ec.holaistg

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment

class ClientesFragment : Fragment(R.layout.fragment_clientes) {

    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?
    ) {
        super.onViewCreated(view, savedInstanceState)

        val tvLista = view.findViewById<TextView>(R.id.tvLista)

        tvLista.text = Datos.clientes.joinToString("\n") {
            "• $it"
        }

        Log.d("FRAG", "ClientesFragment: onViewCreated")
    }

    override fun onDestroyView() {
        Log.d("FRAG", "ClientesFragment: onDestroyView")
        super.onDestroyView()
    }
}
