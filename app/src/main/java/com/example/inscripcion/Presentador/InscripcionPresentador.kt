package com.example.inscripcion.Presentador

class InscripcionPresentador {

    private val montoBase = 1500.0

    fun calcularMontoFinal(promedio: Double): Double {
        return when {
            promedio >= 9.5 -> montoBase * 0.6   // 40% de descuento
            promedio >= 8.5 -> montoBase * 0.8   // 20% de descuento
            else -> montoBase
        }
    }

    fun obtenerMontoBase(): Double {
        return montoBase
    }
}