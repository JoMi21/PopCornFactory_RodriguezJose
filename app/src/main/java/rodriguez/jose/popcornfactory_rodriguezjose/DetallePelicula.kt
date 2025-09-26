package rodriguez.jose.popcornfactory_rodriguezjose

import Pelicula
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class DetallePelicula : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detalle_pelicula)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val bundle = intent.extras

        val iv_pelicula_imagen: ImageView = findViewById(R.id.iv_pelicula_imagen)
        val tv_nombre_pelicula: TextView = findViewById(R.id.tv_nombre_pelicula)
        val tv_pelicula_desc: TextView = findViewById(R.id.tv_pelicula_desc)
        val numberSeats: TextView = findViewById(R.id.seatsLeft)
        val buyTickets: Button = findViewById(R.id.buyTickets)

        val pelicula = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getSerializableExtra("pelicula", Pelicula::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getSerializableExtra("pelicula") as? Pelicula
        }

        // Mostrar datos si el objeto es válido
        pelicula?.let {
            iv_pelicula_imagen.setImageResource(it.header)
            tv_nombre_pelicula.text = it.titilo
            tv_pelicula_desc.text = it.sipnosis

            val seatsDisponibles = 20 - it.seats.size
            numberSeats.text = "$seatsDisponibles seats available"

            buyTickets.isEnabled = seatsDisponibles > 0
            buyTickets.setOnClickListener {
                val intent = Intent(this, SeatsSelection::class.java)
                intent.putExtra("pelicula", pelicula)
                startActivity(intent)
            }
        }

    }
}