public class Usuario {
    // Atributos de la clase Usuario
    private int idUsuario;
    private String nombre;
    private String apellido;
    private int numeroIdentificacion;
    private int librosPrestados = 0; // Usado para llevar el conteo interno

    //CONSTRUCTOR
    public Usuario(int id, String nombre, String apellido, int dni) {
        this.idUsuario = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.numeroIdentificacion = dni;
        this.librosPrestados = 0;
    }

    //MÉTODOS 

    // Método 1: tomarPrestado()
    public void tomarPrestado() {
       if (this.librosPrestados < 3) {
         this.librosPrestados++;
         System.out.println("Libro tomado con exito. Total" + this.librosPrestados);
       }
       else {
        System.out.println("No se pueden tomar prestados más de 3 libros. Límite alcanzado.");
       }
    
    }
    
    // Método 2: devolverLibro()
    public void devolverLibro() {
        if (this.librosPrestados > 0) this.librosPrestados--;
    }

    // Método 3: puedeTomarPrestado()
    public boolean puedeTomarPrestado() {
        return this.librosPrestados < 3; // Lógica basada en el 0..3 del diagrama
    }

    // Método 4: cantidadLibrosPrestados()
    public int cantidadLibrosPrestados() {
        return this.librosPrestados;
    }

    // Método 5: mostrarInformacion()
    public void mostrarInformacion() {
        System.out.println("ID Usuario: " + idUsuario);
        System.out.println("Nombre: " + nombre);
        System.out.println("Apellido: " + apellido);
        System.out.println("Número de Identificación: " + numeroIdentificacion);
        System.out.println("Libros Prestados: " + librosPrestados + "/3");
    
    }

    public boolean tieneEsteIdUsuario(String idUsuarioBusqueda) {
    return this.idUsuario == Integer.parseInt(idUsuarioBusqueda);
}

  
public void informarSituacion() {
    System.out.println("Libros prestados a " + this.nombre + ": " + this.librosPrestados);
}

} 

    


