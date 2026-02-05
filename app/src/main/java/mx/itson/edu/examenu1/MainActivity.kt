package mx.itson.edu.examenu1

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val etC = findViewById<EditText>(R.id.etC)
        val etF = findViewById<EditText>(R.id.etF)
        val etK = findViewById<EditText>(R.id.etK)

        val btnGC = findViewById<Button>(R.id.btnGC)
        val btnGF = findViewById<Button>(R.id.btnGF)
        val btnGK = findViewById<Button>(R.id.btnGK)
        val btnBorrar = findViewById<Button>(R.id.btnBorrar)

        btnGC.setOnClickListener {
            if (etF.text.isNotEmpty()) {
                if (etK.text.isNotEmpty()) {
                    mostrarAlerta(R.string.alert_title_aviso, R.string.alert_msg_fahrenheit)
                }
                val input = etF.text.toString().toDoubleOrNull()
                if (input != null) etC.setText(fahrenheitToCelsius(input).toString())
            } else if (etK.text.isNotEmpty()) {
                val input = etK.text.toString().toDoubleOrNull()
                if (input != null) etC.setText(kelvinToCelsius(input).toString())
            } else {
                mostrarAlerta(R.string.alert_title_error, R.string.alert_msg_no_valor)
            }
        }

        btnGF.setOnClickListener {
            if (etC.text.isNotEmpty()) {
                if (etK.text.isNotEmpty()) {
                    mostrarAlerta(R.string.alert_title_aviso, R.string.alert_msg_celsius)
                }
                val input = etC.text.toString().toDoubleOrNull()
                if (input != null) etF.setText(celsiusToFahrenheit(input).toString())
            } else if (etK.text.isNotEmpty()) {
                val input = etK.text.toString().toDoubleOrNull()
                if (input != null) etF.setText(kelvinToFahrenheit(input).toString())
            } else {
                mostrarAlerta(R.string.alert_title_error, R.string.alert_msg_no_valor)
            }
        }

        btnGK.setOnClickListener {
            if (etC.text.isNotEmpty()) {
                if (etF.text.isNotEmpty()) {
                    mostrarAlerta(R.string.alert_title_aviso, R.string.alert_msg_celsius)
                }
                val input = etC.text.toString().toDoubleOrNull()
                if (input != null) etK.setText(celsiusToKelvin(input).toString())
            } else if (etF.text.isNotEmpty()) {
                val input = etF.text.toString().toDoubleOrNull()
                if (input != null) etK.setText(fahrenheitToKelvin(input).toString())
            } else {
                mostrarAlerta(R.string.alert_title_error, R.string.alert_msg_no_valor)
            }
        }

        btnBorrar.setOnClickListener {
            etC.text.clear()
            etF.text.clear()
            etK.text.clear()
        }
    }

    private fun mostrarAlerta(tituloRes: Int, mensajeRes: Int) {
        AlertDialog.Builder(this)
            .setTitle(tituloRes)
            .setMessage(mensajeRes)
            .setPositiveButton(R.string.alert_btn_aceptar, null)
            .show()
    }

    fun kelvinToCelsius(kelvin: Double): Double = kelvin - 273.15
    fun celsiusToKelvin(celsius: Double): Double = celsius + 273.15
    fun fahrenheitToCelsius(fahrenheit: Double): Double = (fahrenheit - 32) * 5/9
    fun celsiusToFahrenheit(celsius: Double): Double = (celsius * 9/5) + 32
    fun kelvinToFahrenheit(kelvin: Double): Double = celsiusToFahrenheit(kelvinToCelsius(kelvin))
    fun fahrenheitToKelvin(fahrenheit: Double): Double = celsiusToKelvin(fahrenheitToCelsius(fahrenheit))
}