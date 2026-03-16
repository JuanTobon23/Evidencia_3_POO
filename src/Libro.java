public class Libro {
    // Atributos de la clase Libro
    private int id;
    private String titulo;
    private String autor;
    private String genero;
    private int anioPublicacion;
    private boolean disponibilidad;

    // Constructor de la clase Libro 
public Libro(int id, String titulo, String autor, String genero, int anioPublicacion, boolean disponibilidad) {
    this.id = id;
    this.titulo = titulo;
    this.autor = autor;
    this.genero = genero;
    this.anioPublicacion = anioPublicacion;
    this.disponibilidad = disponibilidad;

}

// Método para actualizar disponibilidad del libro
public void actualizarDisponibilidad(boolean disponibilidad) {
    this.disponibilidad = disponibilidad;
}

// Método para verificar si el libro está disponible
public boolean estaDisponible() {
    return disponibilidad;
}

// Método para mostrar información del libro 
public void mostrarInformacion() {
    System.out.println("ID: " + id);
    System.out.println("Título: " + titulo);
    System.out.println("Autor: " + autor);
    System.out.println("Género: " + genero);
    System.out.println("Año de Publicación: " + anioPublicacion);
    if (disponibilidad) {
        System.out.println("Disponibilidad: Disponible");
    } else {
        System.out.println("Disponibilidad: No Disponible");
    }
}

public boolean tieneEsteTitulo(String nombreBusqueda) {
    return this.titulo.equals(nombreBusqueda);
}

public boolean tieneEsteAutor(String autorBusqueda) {
    return this.autor.equals(autorBusqueda);
}

} 



