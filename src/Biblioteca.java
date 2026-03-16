public class Biblioteca {
    //ATRIBUTOS 
    private String nombre;
    private String direccion;
    
    // Listas internas para que los métodos tengan dónde buscar
    private Libro[] inventario = new Libro[10];
    private Usuario[] socios = new Usuario[10];
    private int totalLibros = 0;
    private int totalUsuarios = 0;

    // --- CONSTRUCTOR ---
    public Biblioteca(String nombre, String direccion) {
        this.nombre = nombre;
        this.direccion = direccion;
    }

    //MÉTODOS

    public void mostrarInformacion() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Dirección: " + direccion);
    }

    // Método 1: agregarLibro()
    public void agregarLibro(Libro l) {
        if (totalLibros < 10) {
            inventario[totalLibros] = l;
            totalLibros++;
        }
    }

    // Método 2: registrarUsuario()
    public void registrarUsuario(Usuario u) {
        if (totalUsuarios < 10) {
            socios[totalUsuarios] = u;
            totalUsuarios++;
        }
    }

    // Método 3: prestarLibro()
    public void prestarLibro(Libro l, Usuario u) {
        if (l.estaDisponible() && u.puedeTomarPrestado()) {
            l.actualizarDisponibilidad(false);
            u.tomarPrestado();
            System.out.println("Préstamo concedido.");
        }
    }

    // Método 4: devolverLibro()
    public void devolverLibro(Libro l, Usuario u) {
        l.actualizarDisponibilidad(true);
        u.devolverLibro();
        System.out.println("Devolución procesada.");
    }

    // Método 5: buscarLibroPorTitulo()
public Libro buscarLibroPorTitulo(String titulo) {
    for (int i = 0; i < totalLibros; i++) {
        if (inventario[i].tieneEsteTitulo(titulo)) { 
            return inventario[i];
        }
    }
    return null; // No encontrado
}

    // Método 6: buscarLibroPorAutor()
    public Libro buscarLibroPorAutor(String autor) {
        for (int i = 0; i < totalLibros; i++) {
            if (inventario[i].tieneEsteAutor(autor)) {
                return inventario[i];
            }
        }
        return null; // No encontrado
    }

    // Método 7: buscarUsuario por id()
    public Usuario buscarUsuario(int idUsuario) {
        for (int i = 0; i < totalUsuarios; i++) {
            if (socios[i].tieneEsteIdUsuario(String.valueOf(idUsuario))) {
                return socios[i];
            }
        }
        return null; // No encontrado
    }

    // Método 8: listarLibrosDisponibles()
    public void listarLibrosDisponibles() {
        System.out.println("--- LIBROS DISPONIBLES ---");
        for (int i = 0; i < totalLibros; i++) {
            if (inventario[i].estaDisponible()) {
                inventario[i].mostrarInformacion();
                System.out.println("---");
            }
        }
    }

    // Método 9: listarLibrosPrestados()
    public void listarLibrosPrestados() {
        System.out.println("--- LIBROS PRESTADOS ---");
        for (int i = 0; i < totalLibros; i++) {
            if (!inventario[i].estaDisponible()) {
                inventario[i].mostrarInformacion();
                System.out.println("---");
            }
        }
    }

    // Método 10: librosPrestadosAlUsuario()
public void librosPrestadosAlUsuario(int idUsuario) {
    Usuario usuario = buscarUsuario(idUsuario);
    
    if (usuario != null) {
        usuario.informarSituacion(); 
    } else {
        System.out.println("Usuario no encontrado.");
    }
}



}


