import rodriguez.jose.popcornfactory_rodriguezjose.Cliente
import java.io.Serializable

data class Pelicula (var titilo: String, var image: Int, var header: Int, var sipnosis: String, var seats: ArrayList<Cliente>):
    Serializable {
}