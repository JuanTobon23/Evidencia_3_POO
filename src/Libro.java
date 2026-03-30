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

    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public String getGenero() {
        return genero;
    }

    public int getAnioPublicacion() {
        return anioPublicacion;
    }

    // Método para actualizar disponibilidad del libro
    public void actualizarDisponibilidad(boolean disponibilidad) {
        this.disponibilidad = disponibilidad;
    }

    // Sobrecarga útil para alternar estado rápidamente
    public void actualizarDisponibilidad() {
        this.disponibilidad = !this.disponibilidad;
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
        if (estaDisponible()) {
            System.out.println("Disponibilidad: Disponible");
        } else {
            System.out.println("Disponibilidad: No Disponible");
        }
    }

    public boolean tieneEsteTitulo(String nombreBusqueda) {
        return this.titulo.equalsIgnoreCase(nombreBusqueda);
    }

    public boolean tieneEsteAutor(String autorBusqueda) {
        return this.autor.equalsIgnoreCase(autorBusqueda);
    }
}
