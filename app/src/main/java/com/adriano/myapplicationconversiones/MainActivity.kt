package com.example.myapplicationconversiones

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val txtCantidad = findViewById<EditText>(R.id.txtCantidad)
        val spOrigen = findViewById<Spinner>(R.id.spOrigen)
        val spDestino = findViewById<Spinner>(R.id.spDestino)
        val btnConvertir = findViewById<Button>(R.id.btnConvertir)
        val txtResultado = findViewById<TextView>(R.id.txtResultado)

        val monedas = arrayOf(
            "USD", "EUR", "GBP", "INR", "BRL",
            "MXN", "CNY", "JPY", "PEN"
        )

        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, monedas)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)

        spOrigen.adapter = adapter
        spDestino.adapter = adapter

        btnConvertir.setOnClickListener {
            val cantidadStr = txtCantidad.text.toString()

            if (cantidadStr.isEmpty()) {
                Toast.makeText(this, "Ingrese una cantidad", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val cantidad = cantidadStr.toDouble()
            val origen = spOrigen.selectedItem.toString()
            val destino = spDestino.selectedItem.toString()

            val resultado = Conversor.convertir(cantidad, origen, destino)

            txtResultado.text = "Resultado: %.2f".format(resultado)
        }
    }
}