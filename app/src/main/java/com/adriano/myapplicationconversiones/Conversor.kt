package com.example.myapplicationconversiones

object Conversor {

    fun convertir(cantidad: Double, origen: String, destino: String): Double {

        var enDolares = 0.0

        // Convertir a USD
        when (origen) {
            "USD" -> enDolares = cantidad
            "EUR" -> enDolares = cantidad / 0.92
            "GBP" -> enDolares = cantidad / 0.79
            "INR" -> enDolares = cantidad / 83.10
            "BRL" -> enDolares = cantidad / 5.00
            "MXN" -> enDolares = cantidad / 17.00
            "CNY" -> enDolares = cantidad / 7.20
            "JPY" -> enDolares = cantidad / 150.00
            "PEN" -> enDolares = cantidad / 3.80
        }

        // Convertir a destino
        return when (destino) {
            "USD" -> enDolares
            "EUR" -> enDolares * 0.92
            "GBP" -> enDolares * 0.79
            "INR" -> enDolares * 83.10
            "BRL" -> enDolares * 5.00
            "MXN" -> enDolares * 17.00
            "CNY" -> enDolares * 7.20
            "JPY" -> enDolares * 150.00
            "PEN" -> enDolares * 3.80
            else -> 0.0
        }
    }
}