package com.istg.edu.ec.holaistg

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.LinearLayout
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController

class ProductosFragment :
    Fragment(R.layout.fragment_productos) {

    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?
    ) {
        super.onViewCreated(view, savedInstanceState)

        val tvLista = view.findViewById<TextView>(R.id.tvLista)

        val contenedor = tvLista.parent as LinearLayout
        contenedor.removeView(tvLista)

        contenedor.removeAllViews()

        Datos.productos.forEach { producto ->

            val item = TextView(requireContext()).apply {
                text = "• $producto"
                textSize = 18f
                setPadding(16, 16, 16, 16)

                setOnClickListener {
                    val bundle = Bundle().apply {
                        putString("nombreProducto", producto)
                    }

                    findNavController().navigate(
                        R.id.action_productosFragment_to_detalleFragment,
                        bundle
                    )
                }
            }

            contenedor.addView(item)
        }

        Log.d("FRAG", "ProductosFragment: onViewCreated")
    }

    override fun onDestroyView() {
        Log.d("FRAG", "ProductosFragment: onDestroyView")
        super.onDestroyView()
    }
}
