package com.istg.edu.ec.holaistg

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment

class DetalleFragment : Fragment(R.layout.fragment_detalle) {

    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?
    ) {
        super.onViewCreated(view, savedInstanceState)

        val nombreProducto = arguments?.getString("nombreProducto")

        val txtDetalle = view.findViewById<TextView>(R.id.txtDetalle)

        txtDetalle.text = "Detalle del producto: $nombreProducto"
    }
}
