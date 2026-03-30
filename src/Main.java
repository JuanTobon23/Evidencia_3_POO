import java.time.LocalDate;
public class Main {
  public static void main(String[] args) {
    Biblioteca biblioteca = new Biblioteca("Biblioteca Central", "Calle Principal 123");

        // Referencias de superclase con objetos de subclase (polimorfismo)
        Libro libro1 = new LibroFisico(1, "Cien Anos de Soledad", "Gabriel Garcia Marquez", "Realismo Magico", 1967, true, "A1-03");
        Libro libro2 = new LibroFisico(2, "Don Quijote de la Mancha", "Miguel de Cervantes", "Novela", 1605, true, "B2-01");
        Libro libro3 = new LibroDigital(3, "La Sombra del Viento", "Carlos Ruiz Zafon", "Misterio", 2001, 2);

        Usuario usuario1 = new UsuarioRegular(1, "Juan", "Perez", 123456789);
        Usuario usuario2 = new UsuarioPremium(2, "Maria", "Gomez", 987654321);
        Usuario usuario3 = new UsuarioRegular(3, "Carlos", "Lopez", 456789123);

        // Sobrecargas en Biblioteca
        biblioteca.agregarLibro(libro1, libro2, libro3);
        biblioteca.registrarUsuario(usuario1, usuario2, usuario3);

        System.out.println("=== INFORMACION INICIAL ===");
        libro1.mostrarInformacion();
        System.out.println("---");
        libro3.mostrarInformacion();
        System.out.println("---");
        usuario1.mostrarInformacion();
        System.out.println("---");
        usuario2.mostrarInformacion();

        System.out.println("\n=== PRESTAMOS ===");
        biblioteca.prestarLibro(libro1, usuario1);
        Prestamo prestamoPremium = biblioteca.prestarLibro(libro3, usuario2, 10);

        if (prestamoPremium != null) {
            System.out.println("Se genero un prestamo con fecha limite personalizada:");
            prestamoPremium.mostrarDetalles();
            System.out.println("Dias restantes: " + prestamoPremium.diasRestantes());
        }

        // Sobrecarga de metodos en Usuario
        usuario2.informarSituacion("Seguimiento de prestamos");

        System.out.println("\n=== CONSULTAS DE BIBLIOTECA ===");
        Libro libroBuscado = biblioteca.buscarLibroPorTitulo("Cien Anos de Soledad");
        if (libroBuscado != null) {
            libroBuscado.mostrarInformacion();
        }

        Usuario usuarioBuscado = biblioteca.buscarUsuario(2);
        if (usuarioBuscado != null) {
            usuarioBuscado.mostrarInformacion();
        }

        biblioteca.librosPrestadosAlUsuario(1);

        System.out.println("\n=== DEVOLUCIONES ===");
        biblioteca.devolverLibro(libro1, usuario1);
        biblioteca.devolverLibro(libro3, usuario2);

        // Ejemplo adicional de Prestamo tradicional
        Prestamo prestamoManual = new Prestamo(999, LocalDate.now(), null, LocalDate.now().plusDays(5));
        prestamoManual.mostrarDetalles();
        System.out.println("Esta vencido?: " + prestamoManual.estaVencido());
    }
}