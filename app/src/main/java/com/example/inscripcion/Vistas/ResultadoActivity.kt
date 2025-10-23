package com.example.inscripcion.Vistas

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.inscripcion.R
import com.example.inscripcion.Presentador.InscripcionPresentador

class ResultadoActivity : AppCompatActivity() {

    private lateinit var txtNombre: TextView
    private lateinit var txtCarrera: TextView
    private lateinit var txtPromedio: TextView
    private lateinit var txtMontoBase: TextView
    private lateinit var txtMontoFinal: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_resultado)

        txtNombre = findViewById(R.id.txtNombre)
        txtCarrera = findViewById(R.id.txtCarrera)
        txtPromedio = findViewById(R.id.txtPromedio)
        txtMontoBase = findViewById(R.id.txtMontoBase)
        txtMontoFinal = findViewById(R.id.txtMontoFinal)

        val nombre = intent.getStringExtra("nombre")
        val carrera = intent.getStringExtra("carrera")
        val promedio = intent.getDoubleExtra("promedio", 0.0)

        val presentador = InscripcionPresentador()
        val montoBase = presentador.obtenerMontoBase()
        val montoFinal = presentador.calcularMontoFinal(promedio)

        txtNombre.text = "Nombre: $nombre"
        txtCarrera.text = "Carrera: $carrera"
        txtPromedio.text = "Promedio: $promedio"
        txtMontoBase.text = "Monto base: $montoBase"
        txtMontoFinal.text = "Monto final a pagar: $montoFinal"
    }
}