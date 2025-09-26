package rodriguez.jose.popcornfactory_rodriguezjose

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment

class ResumenCompra : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_resumen_compra)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val asientoSeleccionado = intent.getIntExtra("asiento", -1)

        val nombreFragment = NombreFragment().apply {
            arguments = Bundle().apply {
                putInt("asiento", asientoSeleccionado)
            }
        }

        supportFragmentManager.beginTransaction()
            .add(R.id.fragmentContainer, nombreFragment)
            .commit()
    }
}

class NombreFragment : Fragment() {

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        val view = inflater.inflate(R.layout.fragment_nombre, container, false)

        val etNombre = view.findViewById<EditText>(R.id.etNombreCliente)
        val btnContinuar = view.findViewById<Button>(R.id.btnContinuar)

        btnContinuar.setOnClickListener {
            val nombre = etNombre.text.toString()
            if (nombre.isNotBlank()) {
                val asiento = arguments?.getInt("asiento") ?: -1
                val resumenFragment = ResumenFragment().apply {
                    arguments = Bundle().apply {
                        putString("nombre", nombre)
                        putInt("asiento", asiento)
                    }
                }
                parentFragmentManager.beginTransaction()
                    .replace(R.id.fragmentContainer, resumenFragment)
                    .addToBackStack(null)
                    .commit()
            } else {
                Toast.makeText(requireContext(), "Ingresa tu nombre", Toast.LENGTH_SHORT).show()
            }
        }

        return view
    }
}

class ResumenFragment : Fragment() {

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        val view = inflater.inflate(R.layout.fragment_resumen, container, false)

        val nombre = arguments?.getString("nombre")
        val asiento = arguments?.getInt("asiento")

        view.findViewById<TextView>(R.id.nombre).text = "Cliente: $nombre"
        view.findViewById<TextView>(R.id.asiento).text = "Asiento: $asiento"

        return view
    }
}