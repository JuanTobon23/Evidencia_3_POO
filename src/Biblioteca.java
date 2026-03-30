import java.time.LocalDate;

public class Biblioteca {
    // ATRIBUTOS
    private String nombre;
    private String direccion;

    // Listas internas para que los metodos tengan donde buscar
    private Libro[] inventario = new Libro[20];
    private Usuario[] socios = new Usuario[20];
    private int totalLibros = 0;
    private int totalUsuarios = 0;
    private int secuenciaPrestamos = 1;

    // --- CONSTRUCTOR ---
    public Biblioteca(String nombre, String direccion) {
        this.nombre = nombre;
        this.direccion = direccion;
    }

    // METODOS

    public void mostrarInformacion() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Direccion: " + direccion);
    }

    // Metodo 1: agregarLibro()
    public void agregarLibro(Libro l) {
        if (l == null) {
            return;
        }
        if (totalLibros < inventario.length) {
            inventario[totalLibros] = l;
            totalLibros++;
        }
    }

    // Sobrecarga para agregar varios libros en una sola llamada
    public void agregarLibro(Libro... libros) {
        if (libros == null) {
            return;
        }
        for (Libro libro : libros) {
            agregarLibro(libro);
        }
    }

    // Metodo 2: registrarUsuario()
    public void registrarUsuario(Usuario u) {
        if (u == null) {
            return;
        }
        if (totalUsuarios < socios.length) {
            socios[totalUsuarios] = u;
            totalUsuarios++;
        }
    }

    // Sobrecarga para registrar varios usuarios
    public void registrarUsuario(Usuario... usuarios) {
        if (usuarios == null) {
            return;
        }
        for (Usuario usuario : usuarios) {
            registrarUsuario(usuario);
        }
    }

    // Metodo 3: prestarLibro()
    public void prestarLibro(Libro l, Usuario u) {
        if (l != null && u != null && l.estaDisponible() && u.puedeTomarPrestado()) {
            l.actualizarDisponibilidad(false);
            u.tomarPrestado(l);
            System.out.println("Prestamo concedido.");
        } else {
            System.out.println("No fue posible realizar el prestamo.");
        }
    }

    // Sobrecarga con duracion para generar un comprobante de prestamo
    public Prestamo prestarLibro(Libro l, Usuario u, int diasPrestamo) {
        prestarLibro(l, u);
        if (l != null && u != null && !l.estaDisponible()) {
            LocalDate inicio = LocalDate.now();
            LocalDate limite = inicio.plusDays(Math.max(1, diasPrestamo));
            return new Prestamo(secuenciaPrestamos++, inicio, null, limite);
        }
        return null;
    }

    // Metodo 4: devolverLibro()
    public void devolverLibro(Libro l, Usuario u) {
        if (l == null || u == null) {
            return;
        }
        l.actualizarDisponibilidad(true);
        u.devolverLibro();
        System.out.println("Devolucion procesada.");
    }

    // Metodo 5: buscarLibroPorTitulo()
    public Libro buscarLibroPorTitulo(String titulo) {
        for (int i = 0; i < totalLibros; i++) {
            if (inventario[i].tieneEsteTitulo(titulo)) {
                return inventario[i];
            }
        }
        return null;
    }

    // Metodo 6: buscarLibroPorAutor()
    public Libro buscarLibroPorAutor(String autor) {
        for (int i = 0; i < totalLibros; i++) {
            if (inventario[i].tieneEsteAutor(autor)) {
                return inventario[i];
            }
        }
        return null;
    }

    // Metodo 7: buscarUsuario por id()
    public Usuario buscarUsuario(int idUsuario) {
        for (int i = 0; i < totalUsuarios; i++) {
            if (socios[i].tieneEsteIdUsuario(String.valueOf(idUsuario))) {
                return socios[i];
            }
        }
        return null;
    }

    // Metodo 8: listarLibrosDisponibles()
    public void listarLibrosDisponibles() {
        System.out.println("--- LIBROS DISPONIBLES ---");
        for (int i = 0; i < totalLibros; i++) {
            if (inventario[i].estaDisponible()) {
                inventario[i].mostrarInformacion();
                System.out.println("---");
            }
        }
    }

    // Metodo 9: listarLibrosPrestados()
    public void listarLibrosPrestados() {
        System.out.println("--- LIBROS PRESTADOS ---");
        for (int i = 0; i < totalLibros; i++) {
            if (!inventario[i].estaDisponible()) {
                inventario[i].mostrarInformacion();
                System.out.println("---");
            }
        }
    }

    // Metodo 10: librosPrestadosAlUsuario()
    public void librosPrestadosAlUsuario(int idUsuario) {
        Usuario usuario = buscarUsuario(idUsuario);

        if (usuario != null) {
            usuario.informarSituacion("Consulta en biblioteca");
        } else {
            System.out.println("Usuario no encontrado.");
        }
    }
}
