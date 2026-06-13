//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
// clase principal( Punto de entrada de la practica)
//Cordina la creación de datos y ejecuta las pruebas del sistema.
public class Main {
    public static void main(String[] args) {
        //1. Instancia del gestor.
        // se creo el objeto gestor el cual internamente inicializara la lista vacía.
        GestorPelicula gestor = new GestorPelicula();

   // 2. Se creo instancia de peliculas(una disponible y otras no)
   //pasamos al constructor:(id, nombre, disponible)

        Pelicula pelicula1 = new Pelicula(1,"interstellar",true);
        Pelicula pelicula2 = new Pelicula(2,"Aladin",false);
        Pelicula pelicula3 = new Pelicula(3,"Volver al futuro",false);
        Pelicula pelicula4 = new Pelicula(4,"Resplandor",false);

        // Se almacena  los objetos individuales dentro de la colección del gestor.
        gestor.agregarPelicula(pelicula1);
        gestor.agregarPelicula(pelicula2);
        gestor.agregarPelicula(pelicula3);
        gestor.agregarPelicula(pelicula4);

// Se muestra el estado inicial en el catálogo completo.
        System.out.println("==Lista inicial de peliculas==");
        gestor.obtenerPeliculaDisponible().forEach(System.out::println);
        System.out.println();

        //3.Operacion: Eliminar una pelicula

        System.out.println("->Marcando pelicula con ID 1...");
        //El gestor busca el ID1 y lo remueve de la lista.
        gestor.eliminarPelicula(1);
        System.out.println();

        //4.Operacion: Marcar una pelicula como disponible o activa

        System.out.println("->Marca pelicula con ID 2  como disponible...");
        //El gestor busca el ID 2 y cambia su atributo 'disponible de false a true'
        gestor.marcarPeliculaComoDisponible(2);
        System.out.println();

        //5. Operación: Mostrar la lista de pelicula no disponibles.

        System.out.println("=== Películas no disponibles ===");
        //-'Interstellar'(ID1)Fue eliminada.
        //-'Aladin' (ID2) Cambió a disponible(true)
        //-'VOlver al futuro' (ID3)Siempre fue disponible(true)
        //-'Resplandor' (ID4)sigue sin estar disponible(false)
        if(gestor.ObtenerPeliculasNoDisponibles().isEmpty()){
            System.out.println("No hay peliculas no disponibles.");
        } else{
          gestor.ObtenerPeliculasNoDisponibles().forEach(System.out::println);
    }
}
}
