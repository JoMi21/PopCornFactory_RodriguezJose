package rodriguez.jose.popcornfactory_rodriguezjose

import Pelicula
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.widget.Button
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.setPadding
import androidx.media3.datasource.DataSource

class SeatsSelection : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_seats_selection)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val pelicula = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getSerializableExtra("pelicula", Pelicula::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getSerializableExtra("pelicula") as? Pelicula
        }

        val title: TextView = findViewById(R.id.titleSeats)
        title.text = pelicula?.titilo

        val confirm: Button = findViewById(R.id.confirm)


        val row1: RadioGroup = findViewById(R.id.row1)
        val row2: RadioGroup = findViewById(R.id.row2)
        val row3: RadioGroup = findViewById(R.id.row3)
        val row4: RadioGroup = findViewById(R.id.row4)

        confirm.setOnClickListener {
            //TODO añadir logica para reservar el lugar seleccionado por el usuario
            //Hacer una nueva actividad donde se vea el resumen de la compra es decir se agregue el nombre del cliente y se vea el asiento que se selecciono

            val selectedId = listOf(row1, row2, row3, row4)
                .map { it.checkedRadioButtonId }
                .firstOrNull { it != -1 }

            if (selectedId == null) {
                Toast.makeText(this, "Selecciona un asiento", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val selectedButton = findViewById<RadioButton>(selectedId)
            val asientoNumero = selectedButton.tag?.toString()?.toIntOrNull()
            if (asientoNumero == null) {
                Toast.makeText(this, "Error al leer el número de asiento", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val ocupado = pelicula?.seats?.any { it.asiento == asientoNumero } == true
            if (ocupado) {
                Toast.makeText(this, "Ese asiento ya está ocupado", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val cliente = Cliente("Miguel", "Tarjeta", asientoNumero)
            pelicula?.seats?.add(cliente)

            selectedButton.isEnabled = false
            selectedButton.background = getDrawable(R.drawable.radio_disabled)

            val intent = Intent(this, ResumenCompra::class.java)
            intent.putExtra("pelicula", pelicula)
            intent.putExtra("cliente", cliente)
            startActivity(intent)

        }

        row1.setOnCheckedChangeListener { group, checkedId ->

            if (checkedId>-1){
                row2.clearCheck()
                row3.clearCheck()
                row4.clearCheck()

                row1.check(checkedId)
            }
        }

        row2.setOnCheckedChangeListener { group, checkedId ->

            if (checkedId>-1){
                row1.clearCheck()
                row3.clearCheck()
                row4.clearCheck()

                row2.check(checkedId)
            }
        }

        row3.setOnCheckedChangeListener { group, checkedId ->

            if (checkedId>-1){
                row1.clearCheck()
                row2.clearCheck()
                row4.clearCheck()

                row3.check(checkedId)
            }
        }

        row4.setOnCheckedChangeListener { group, checkedId ->

            if (checkedId>-1){
                row1.clearCheck()
                row2.clearCheck()
                row3.clearCheck()

                row4.check(checkedId)
            }
        }
    }
}