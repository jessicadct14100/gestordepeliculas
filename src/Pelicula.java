/**
 *REPRESENTAR LA ENTIDAD DE UNA PELÍCULA EN EL SISTEMA.
 */
public class Pelicula {
//Atributos:
     //identicador único de la pelicula.
    int id;
    //Nombre de la pelicula
    String nombre;
    // Estado de disponibilidad inicial (Indica si esta disponible)
    boolean disponible;

    //constructor para inicializar una nueva pelicula con todos sus datos.
    public Pelicula(int id,String nombre,boolean disponible){
        this.id = id;
        this.nombre = nombre;
        this.disponible = disponible;
    }
    //MÉTODOS getters y setters (Control de acesso a los datos)

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }
    //Se sobrescribe el métodos tosString de la clase object.
    //Permite que al imprimr el objeto(System.out.println(pelicula))
    // se muestre un texto legible en un lugar de la dirección de memoria.
    @Override
    public String toString(){
        return "ID:" + id +
                ", Nombre: "+ nombre +
                ", Disponible: " + disponible;


    }
}
