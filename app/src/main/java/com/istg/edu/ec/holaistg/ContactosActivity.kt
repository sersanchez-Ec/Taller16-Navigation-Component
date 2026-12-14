package com.istg.edu.ec.holaistg

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class ContactosActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_contactos)

        // Referencia al RecyclerView
        val rvContactos =
            findViewById<RecyclerView>(R.id.rvContactos)

        // Cuadrícula de dos columnas
        rvContactos.layoutManager =
            GridLayoutManager(this, 2)

        // Adaptador con las acciones de los contactos
        val adapter = ContactoAdapter(
            Agenda.contactos,

            // Parte A: abrir marcador
            alTocar = { contacto ->
                val marcar = Intent(
                    Intent.ACTION_DIAL,
                    Uri.parse("tel:" + contacto.telefono)
                )
                abrir(marcar)
            },

            // Parte B: compartir contacto
            alMantener = { contacto ->
                val enviar = Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(
                        Intent.EXTRA_TEXT,
                        "${contacto.nombre}: ${contacto.telefono}"
                    )
                }

                abrir(
                    Intent.createChooser(
                        enviar,
                        getString(R.string.compartir_con)
                    )
                )
            }
        )

        rvContactos.adapter = adapter

        // Parte C: abrir mapa del ISTG
        val btnMapa = findViewById<Button>(R.id.btnMapa)

        btnMapa.setOnClickListener {
            val q = Uri.encode(
                "Instituto Superior Tecnológico Guayaquil"
            )

            val mapa = Intent(
                Intent.ACTION_VIEW,
                Uri.parse("geo:0,0?q=$q")
            )

            abrir(mapa)
        }
    }

    // Función para abrir aplicaciones externas
    private fun abrir(intent: Intent) {
        try {
            startActivity(intent)
        } catch (e: ActivityNotFoundException) {
            Toast.makeText(
                this,
                R.string.sin_app,
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}
