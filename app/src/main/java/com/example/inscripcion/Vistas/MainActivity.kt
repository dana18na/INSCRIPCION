package com.example.inscripcion.Vistas

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.inscripcion.R
import com.example.inscripcion.Modelo.Estudiante

class MainActivity : AppCompatActivity() {

    private lateinit var edtMatricula: EditText
    private lateinit var edtNombre: EditText
    private lateinit var edtPromedio: EditText
    private lateinit var spnCarrera: Spinner
    private lateinit var btnEnviar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        edtMatricula = findViewById(R.id.edtMatricula)
        edtNombre = findViewById(R.id.edtNombre)
        edtPromedio = findViewById(R.id.edtPromedio)
        spnCarrera = findViewById(R.id.spnCarrera)
        btnEnviar = findViewById(R.id.btnEnviar)

        val carreras = arrayOf(
            "Ingeniería en TI",
            "Contaduría",
            "Administración",
            "Mecánica",
            "Ingeniería Civil",
            "Ingeniería en Alimentos",
            "Gastronomía",
            "Agrobiotecnología",
            "Mecatrónica",
            "Mercadotecnia"
        )

        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, carreras)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spnCarrera.adapter = adapter

        btnEnviar.setOnClickListener {
            val matricula = edtMatricula.text.toString()
            val nombre = edtNombre.text.toString()
            val promedioStr = edtPromedio.text.toString()

            if (matricula.isEmpty() || nombre.isEmpty() || promedioStr.isEmpty()) {
                Toast.makeText(this, "Por favor llena todos los campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val promedio = promedioStr.toDoubleOrNull()
            if (promedio == null) {
                Toast.makeText(this, "El promedio debe ser numérico", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val carrera = spnCarrera.selectedItem.toString()
            val estudiante = Estudiante(matricula, nombre, promedio, carrera)

            val intent = Intent(this, ResultadoActivity::class.java).apply {
                putExtra("nombre", estudiante.nombre)
                putExtra("carrera", estudiante.carrera)
                putExtra("promedio", estudiante.promedio)
            }
            startActivity(intent)
        }
    }
}