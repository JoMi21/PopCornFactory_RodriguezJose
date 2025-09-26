package rodriguez.jose.popcornfactory_rodriguezjose

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class DetalleSerie : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detalle_serie)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val bundle = intent.extras

        val tv_serie_imagen: ImageView = findViewById(R.id.tv_serie_imagen)
        val tv_nombre_serie: TextView = findViewById(R.id.tv_nombre_serie)
        val tv_serie_desc: TextView = findViewById(R.id.tv_serie_desc)

        if (bundle != null) {
            tv_serie_imagen.setImageResource(bundle.getInt("header"))
            tv_nombre_serie.setText(bundle.getString("titulo"))
            tv_serie_desc.setText(bundle.getString("sipnosis"))
        }
    }
}