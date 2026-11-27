package com.d20records.esperanza

import android.app.Activity
import android.app.AlertDialog
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import java.util.Locale

class MainActivity : Activity(), TextToSpeech.OnInitListener {
    private var tts: TextToSpeech? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        tts = TextToSpeech(this, this)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 28, 28, 28)
            setBackgroundColor(0xFFF7F4EC.toInt())
        }

        val title = TextView(this).apply {
            text = "¡Bienvenido,\nseñor Salvador!"
            textSize = 34f
            setTextColor(0xFF173B2A.toInt())
            gravity = Gravity.CENTER
        }
        root.addView(title, matchWrap())

        val greeting = TextView(this).apply {
            text = "¿Cómo se siente el día de hoy, profe?"
            textSize = 23f
            setTextColor(0xFF222222.toInt())
            gravity = Gravity.CENTER
            setPadding(0, 22, 0, 26)
        }
        root.addView(greeting, matchWrap())

        val help = makeButton("NECESITO ALGO", 0xFF18864B.toInt())
        root.addView(help, buttonParams())
        help.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("¿Qué necesita, señor Salvador?")
                .setItems(arrayOf("Enviar un audio a la familia", "Llamar a un familiar")) { _, which ->
                    if (which == 0) {
                        AlertDialog.Builder(this)
                            .setTitle("Mensaje de voz")
                            .setMessage("En la siguiente etapa conectaremos esta opción para grabar y enviar el audio directamente a la familia.")
                            .setPositiveButton("Entendido", null)
                            .show()
                    } else {
                        AlertDialog.Builder(this)
                            .setTitle("Llamar a la familia")
                            .setMessage("En la siguiente etapa configuraremos el número del familiar que recibirá la llamada.")
                            .setPositiveButton("Entendido", null)
                            .show()
                    }
                }.show()
        }

        val emergency = makeButton("EMERGENCIA", 0xFFB3261E.toInt())
        root.addView(emergency, buttonParams())
        emergency.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("¿Es una emergencia?")
                .setMessage("Esta versión inicial todavía no envía alertas a la familia. No la use como sistema de emergencia. Si necesita ayuda urgente en Colombia, llame al 123.")
                .setNegativeButton("Cancelar", null)
                .setPositiveButton("Llamar al 123") { _, _ ->
                    try {
                        startActivity(Intent(Intent.ACTION_DIAL, Uri.parse("tel:123")))
                    } catch (_: Exception) {
                        Toast.makeText(this, "No se pudo abrir el teléfono.", Toast.LENGTH_LONG).show()
                    }
                }.show()
        }

        val note = TextView(this).apply {
            text = "Esperanza está aquí para acompañarlo."
            textSize = 17f
            setTextColor(0xFF555555.toInt())
            gravity = Gravity.CENTER
            setPadding(0, 28, 0, 0)
        }
        root.addView(note, matchWrap())
        setContentView(root)
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            tts?.language = Locale("es", "CO")
            tts?.setSpeechRate(0.88f)
            tts?.speak(
                "Bienvenido, señor Salvador. ¿Cómo se siente el día de hoy, profe?",
                TextToSpeech.QUEUE_FLUSH,
                null,
                "saludo_inicial"
            )
        }
    }

    private fun makeButton(label: String, color: Int) = Button(this).apply {
        text = label
        textSize = 23f
        setTextColor(0xFFFFFFFF.toInt())
        setBackgroundColor(color)
        isAllCaps = false
        minHeight = 88
        gravity = Gravity.CENTER
    }

    private fun matchWrap() = LinearLayout.LayoutParams(
        ViewGroup.LayoutParams.MATCH_PARENT,
        ViewGroup.LayoutParams.WRAP_CONTENT
    )

    private fun buttonParams() = LinearLayout.LayoutParams(
        ViewGroup.LayoutParams.MATCH_PARENT,
        100
    ).apply { setMargins(0, 12, 0, 12) }

    override fun onDestroy() {
        tts?.stop()
        tts?.shutdown()
        super.onDestroy()
    }
}
