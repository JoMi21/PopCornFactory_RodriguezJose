package rodriguez.jose.popcornfactory_rodriguezjose

import Pelicula
import Serie
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.GridView
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MenuCategoria : AppCompatActivity() {

    var adapterPeliculas: PeliculaAdapter? = null

    var adapterSeries: SerieAdapter? = null

    var series = ArrayList<Serie>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_menu_categoria)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val gridView = findViewById<GridView>(R.id.gridView)
        val gridViewSeries = findViewById<GridView>(R.id.gridViewSeries)

        cargarPeliculasYSeries()
        Catalogo.cargarPeliculas()

        adapterPeliculas = PeliculaAdapter(this, Catalogo.peliculas)
        adapterSeries = SerieAdapter(this, series)
        gridView.adapter = adapterPeliculas
        gridViewSeries.adapter = adapterSeries
    }

    fun cargarPeliculasYSeries() {
        series.add(Serie("Bones", R.drawable.bones, R.drawable.bonesheader, "Dr. Temperance Brennan is a brilliant, but lonely, anthropologist whom is approached by an " +
                "ambitious FBI agent, named Seely Booth, to help the bureau solve a series of unsolved crimes by " +
                "identifying the long-dead bodies of missing persons by their bone structure. But both Agent Booth " +
                "and Dr. Brennan and her team come up again a variety of interference from red tape, corruption, " +
                "and local noncooperation."))
        series.add(Serie("Dr. House", R.drawable.drhouse, R.drawable.househeader,"The series follows the life of anti-social, pain killer addict, witty and arrogant medical doctor Gregory " +
                "House (Hugh Laurie) with only half a muscle in his right leg. He and his team of medical doctors try " +
                "to cure complex and rare diseases from very ill ordinary people in the United States of America."))
        series.add(Serie("Smallville", R.drawable.smallville, R.drawable.smallvilleheader, "The numerous miraculous rescues by the local wonder boy Clark have aroused suspicions amongst " +
                "colonials of Smallville. Interestingly, the boy has managed to downplay his acts of various heroic " +
                "egresses in the past. They say he&s either too fast or has a penchant for finding trouble. He was " +
                "found by Martha and Jonathan Kent on the day of the Meteor Shower, and subsequently adopted. " +
                "Clarks friend Lex Luthor, the only heir of Luthorcorp, has been secretly investigating grounds for " +
                "Clarks outlandish valor. However, on the face of it, Clark just seems a normal boy whos slightly " +
                "more secretive than usual."))
        series.add(Serie("Dr. Who",R.drawable.drwho,R.drawable.drwhoheader, "Traveling across time and space, the immortal time-lord known as &#39;The Doctor&#39; travels across the " +
                "universe with his many companions and his loyal shape-shifting space-ship: The TARDIS. The " +
                "Doctor faces many threats across many generations: from The Daleks, The Cybermen and his time-" +
                "lord adversary The Master to the sinister Davros, creator of The Daleks."))
        series.add(Serie("Friends", R.drawable.friends,R.drawable.friendsheader, "Rachel Green, Ross Geller, Monica Geller, Joey Tribbiani, Chandler Bing and Phoebe Buffay are " +
                "six 20 something year-olds, living off of one another in the heart of New York City. Over the course " +
                "of ten years, this average group of buddies goes through massive mayhem, family trouble, past and " +
                "future romances, fights, laughs, tears and surprises as they learn what it really means to be a " +
                "friend."))
        series.add(Serie("Suits", R.drawable.suits,R.drawable.suitsheader, "While running from a drug deal gone bad, brilliant young college dropout Mike Ross slips into a job " +
                "interview with one of New York City best legal closers, Harvey Specter. Tired of cookie-cutter law-" +
                "school grads, Harvey takes a gamble by hiring Mike on the spot after recognizing his raw talent and " +
                "photographic memory. Mike and Harvey are a winning team. Although Mike is a genius, he still has " +
                "a lot to learn about law; and while Harvey might seem like an emotionless, cold-blooded shark, " +
                "Mike sympathy and concern for their cases and clients will help remind Harvey why he went into " +
                "law in the first place. Mike other allies in the office include the firm best paralegal Rachel and " +
                "Harvey no-nonsense assistant Donna. Proving to be an irrepressible duo and invaluable to the " +
                "practice, Mike and Harvey must keep their secret from everyone including managing partner " +
                "Jessica and Harvey archnemesis Louis, who seems intent on making Mike life as difficult as " +
                "possible."))

    }

    class PeliculaAdapter: BaseAdapter {
        var peliculas = ArrayList<Pelicula>()
        var context: Context? = null

        constructor(context: Context, peliculas: ArrayList<Pelicula>) : super() {
            this.context = context
            this.peliculas = peliculas
        }

        override fun getCount(): Int {
            return peliculas.size
        }

        override fun getItem(p0: Int): Any? {
            return peliculas[p0]
        }

        override fun getItemId(p0: Int): Long {
            return p0.toLong()
        }

        override fun getView(
            p0: Int,
            p1: View?,
            p2: ViewGroup?
        ): View? {
            var pelicula = peliculas[p0]
            var inflator = LayoutInflater.from(context)
            var vista = inflator.inflate(R.layout.pelicula, null)

            val imagen = vista.findViewById<ImageView>(R.id.iv_pelicula)
            val nombre = vista.findViewById<TextView>(R.id.tv_nombre)

            imagen.setImageResource(pelicula.image)
            nombre.text = pelicula.titilo

            imagen.setOnClickListener {
                var seatsAvailable = 20-pelicula.seats.size
                Log.d("SEATS", "$seatsAvailable")
                val intent = Intent(context, DetallePelicula::class.java)
                intent.putExtra("pelicula", pelicula)
                context?.startActivity(intent)
            }

            return vista

        }
    }

    class SerieAdapter: BaseAdapter {

        var series = ArrayList<Serie>()

        var context: Context? = null

        constructor(context: Context, series: ArrayList<Serie>) : super() {
            this.context = context
            this.series = series
        }

        override fun getCount(): Int {
            return series.size
        }

        override fun getItem(p0: Int): Any? {
            return series[p0]
        }

        override fun getItemId(p0: Int): Long {
            return p0.toLong()
        }

        override fun getView(
            p0: Int,
            p1: View?,
            p2: ViewGroup?
        ): View? {
            var serie = series[p0]
            var inflator = LayoutInflater.from(context)
            var vista = inflator.inflate(R.layout.serie, null)

            val imagen = vista.findViewById<ImageView>(R.id.tv_serie)
            val nombre = vista.findViewById<TextView>(R.id.tv_nombre_serie)

            imagen.setImageResource(serie.image)
            nombre.text = serie.titulo

            imagen.setOnClickListener {
                val intent = Intent(context, DetalleSerie::class.java)
                intent.putExtra("titulo", serie.titulo)
                intent.putExtra("image", serie.image)
                intent.putExtra("header", serie.header)
                intent.putExtra("sipnosis", serie.sipnosis)
                context?.startActivity(intent)
            }

            return vista

        }

    }


}