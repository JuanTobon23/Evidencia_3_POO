public class Usuario {
    // Atributos de la clase Usuario
    private int idUsuario;
    private String nombre;
    private String apellido;
    private int numeroIdentificacion;
    private int librosPrestados = 0;

    // CONSTRUCTOR
    public Usuario(int id, String nombre, String apellido, int dni) {
        this.idUsuario = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.numeroIdentificacion = dni;
        this.librosPrestados = 0;
    }

    // Muestra polimorfismo: las subclases pueden cambiar su limite
    protected int getLimitePrestamo() {
        return 3;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public String getNombreCompleto() {
        return nombre + " " + apellido;
    }

    public int getNumeroIdentificacion() {
        return numeroIdentificacion;
    }

    // Metodo 1: tomarPrestado()
    public void tomarPrestado() {
        if (this.puedeTomarPrestado()) {
            this.librosPrestados++;
            System.out.println("Libro tomado con exito. Total: " + this.librosPrestados);
        } else {
            System.out.println("No se pueden tomar prestados mas de " + getLimitePrestamo() + " libros. Limite alcanzado.");
        }
    }

    // Sobrecarga de metodo: permite asociar el prestamo a un libro concreto
    public void tomarPrestado(Libro libro) {
        tomarPrestado();
        if (libro != null) {
            System.out.println("Usuario " + getNombreCompleto() + " realizo una solicitud de prestamo.");
        }
    }

    // Metodo 2: devolverLibro()
    public void devolverLibro() {
        if (this.librosPrestados > 0) {
            this.librosPrestados--;
        }
    }

    // Metodo 3: puedeTomarPrestado()
    public boolean puedeTomarPrestado() {
        return this.librosPrestados < getLimitePrestamo();
    }

    // Metodo 4: cantidadLibrosPrestados()
    public int cantidadLibrosPrestados() {
        return this.librosPrestados;
    }

    // Metodo 5: mostrarInformacion()
    public void mostrarInformacion() {
        System.out.println("ID Usuario: " + idUsuario);
        System.out.println("Nombre: " + nombre);
        System.out.println("Apellido: " + apellido);
        System.out.println("Numero de Identificacion: " + numeroIdentificacion);
        System.out.println("Libros Prestados: " + librosPrestados + "/" + getLimitePrestamo());
    }

    public boolean tieneEsteIdUsuario(String idUsuarioBusqueda) {
        return this.idUsuario == Integer.parseInt(idUsuarioBusqueda);
    }

    public void informarSituacion() {
        System.out.println("Libros prestados a " + this.nombre + ": " + this.librosPrestados + "/" + getLimitePrestamo());
    }

    // Sobrecarga de metodo para agregar contexto al reporte
    public void informarSituacion(String contexto) {
        System.out.println("[" + contexto + "]");
        informarSituacion();
    }
}
