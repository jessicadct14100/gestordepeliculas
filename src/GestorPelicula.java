import java.util.ArrayList;
import java.util.List;
// Clase controladora que gestiona la colección de peliculas.

public class GestorPelicula {
    private final List<Pelicula> ListaPelicula;

    //Constructor que inicializa la lista vacía para evitar un nullPointerException.
    public GestorPelicula() {
        this.ListaPelicula = new ArrayList<>();
    }

    //Agrega una pelicula al listado general.
    public void agregarPelicula(Pelicula pelicula) {
        ListaPelicula.add(pelicula);
    }

    //Eliminar una pelicula mediante una expresión Lambda.
    // el metodo removeif recorre la lista y elimina los elementos que cumple la condición.
    public void eliminarPelicula(int id) {
        ListaPelicula.removeIf(pelicula -> pelicula.getId() == id);
    }

    //Retorno el catálogo completo.
    //Retorna una nueva lista copia para proteger la lista original de modificaciones externas.
    public List<Pelicula> obtenerPeliculaDisponible() {
        return new ArrayList<>(ListaPelicula);
    }
    //Filtra y retorna únicamente las peliculas cuyo atributo disponible sea verdadero.

    public List<Pelicula> obtenerPeliculaDisponibles() {
        List<Pelicula> disponibles = new ArrayList<>();
        for (Pelicula p : ListaPelicula) {
            if (p.isDisponible()) {
                disponibles.add(p);
            }
        }
        return disponibles;
    }
//Busca una película por su ID y cambia su estado a disponible.
    public List<Pelicula> ObtenerPeliculasNoDisponibles() {
     List<Pelicula> noDisponibles = new ArrayList<>();
     for (Pelicula p : ListaPelicula){
         if(!p.isDisponible()){
             noDisponibles.add(p);
         }
     }
     return noDisponibles;
    }
    public void  marcarPeliculaComoDisponible(int id){
        for (Pelicula p : ListaPelicula){
            if (p.getId() ==id){
                p.setDisponible(true);
                break;
            }
        }
    }
}
