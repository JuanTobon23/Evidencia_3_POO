import java.time.LocalDate;
public class Main {
  public static void main(String[] args) {
    
    // Implementando metodos de la clase Libro
    // Crear algunos libros
    Libro Libro1 = new Libro(1, "Cien Años de Soledad", "Gabriel García Márquez", "Realismo Mágico", 1967, true);
    Libro Libro2 = new Libro(2, "Don Quijote de la Mancha", "Miguel de Cervantes", "Novela", 1605, true);
    Libro Libro3 = new Libro(3, "La Sombra del Viento", "Carlos Ruiz Zafón", "Misterio", 2001, true);

   //Mostrar estado inicial de los libros
    System.out.println("Estado inicial: ");
   Libro1.mostrarInformacion();
   Libro2.mostrarInformacion(); 
    Libro3.mostrarInformacion();
    
    // Actualizar disponibilidad de los libros
     Libro1.actualizarDisponibilidad(false); // El libro 1 no esta disponible
     Libro2.actualizarDisponibilidad(false); // El libro 2 no esta disponible
     Libro3.actualizarDisponibilidad(true); // El libro 3 esta disponible

     //Mostrar estado después de actualizar disponibilidad
     System.out.println("\nEstado después de actualizar disponibilidad: ");
     Libro1.mostrarInformacion();
     Libro2.mostrarInformacion();
     Libro3.mostrarInformacion();
    

    // Implementando metodos de la clase Usuario 
    // Crear algunos usuarios
    Usuario Usuario1 = new Usuario(1, "Juan", "Pérez", 123456789);
    Usuario Usuario2 = new Usuario(2, "María", "Gómez", 987654321);
    Usuario Usuario3 = new Usuario(3, "Carlos", "López", 456789123);

    // Mostrar información de los usuarios
    System.out.println("\nInformación de Usuarios");
    Usuario1.mostrarInformacion();
    Usuario2.mostrarInformacion();
    Usuario3.mostrarInformacion();

    // Implementado metodo para tomar prestado un libro  
    Usuario1.tomarPrestado(); // Juan toma prestado un libro
      Usuario1.tomarPrestado(); // Juan toma prestado otro libro
      Usuario2.tomarPrestado(); // María toma prestado un libro
  
      // Mostrar información de los usuarios después de tomar prestados libros
      System.out.println("\nInformación de Usuarios después de tomar prestados libros");
      Usuario1.mostrarInformacion();
      Usuario2.mostrarInformacion();
      Usuario3.mostrarInformacion();
  
      // Implementado metodo para devolver un libro
      Usuario1.devolverLibro(); // Juan devuelve un libro
  
      System.out.println("\nInformación de Usuarios después de devolver un libro ");
      Usuario1.mostrarInformacion();
       

      //Implementado metodo para verificar si un usuario puede tomar prestado otro libro
      Usuario3.puedeTomarPrestado();
      System.out.println("\n¿Puede Carlos tomar prestado otro libro? " + Usuario3.puedeTomarPrestado());

      //Implementando metodo para mostrar la cantidad de libros prestados por un usuario
      Usuario3.cantidadLibrosPrestados();
      System.out.println("\nCantidad de libros prestados por Carlos: " + Usuario3.cantidadLibrosPrestados());

      //Implementando metodos de la clase Prestamo
      Prestamo Prestamo1 = new Prestamo(1, LocalDate.now().withYear(2026).withMonth(3).withDayOfMonth(15), null, LocalDate.of(2026, 3, 14));
      Prestamo Prestamo2 = new Prestamo(2, LocalDate.now().withYear(2026).withMonth(3).withDayOfMonth(15), null, LocalDate.of(2026, 3, 20));
      Prestamo Prestamo3 = new Prestamo(3, LocalDate.now().withYear(2026).withMonth(3).withDayOfMonth(15), null, LocalDate.of(2026, 3, 10));

      //Metodo para registrar la devolución de un libro
      Prestamo1.registrarDevolución(LocalDate.now()); // Juan registra la devolución de un libro
      System.out.println("\nInformación de Usuarios después de registrar la devolución de un libro");
      Usuario1.mostrarInformacion();

      //Metodo para verificar si un préstamo está vencido
      Prestamo1.estaVencido();
      Prestamo2.estaVencido();
      Prestamo3.estaVencido();
      System.out.println("\n¿Está el préstamo 1 vencido? " + Prestamo1.estaVencido());
      System.out.println("¿Está el préstamo 2 vencido? " + Prestamo2.estaVencido());
      System.out.println("¿Está el préstamo 3 vencido? " + Prestamo3.estaVencido());

      //Metodo para calcular los días restantes para la fecha límite de devolución
      Prestamo1.diasRestantes();
      Prestamo2.diasRestantes();
      Prestamo3.diasRestantes();

      System.out.println("\nDías restantes para el préstamo 1: " + Prestamo1.diasRestantes());
      System.out.println("Días restantes para el préstamo 2: " + Prestamo2.diasRestantes());
      System.out.println("Días restantes para el préstamo 3: " + Prestamo3.diasRestantes());

      //Implementando metodos de la clase Biblioteca
      Biblioteca Biblioteca = new Biblioteca("Biblioteca Central", "Calle Principal 123");

      // Método para agregar libros a la biblioteca
      Biblioteca.agregarLibro(Libro1);
      Biblioteca.agregarLibro(Libro2);
      Biblioteca.agregarLibro(Libro3);

      // Método para registrar usuarios en la biblioteca
      Biblioteca.registrarUsuario(Usuario1);
      Biblioteca.registrarUsuario(Usuario2);
      Biblioteca.registrarUsuario(Usuario3);

      // Método para prestar un libro a un usuario
      Biblioteca.prestarLibro(Libro3, Usuario3); // Carlos toma prestado el libro 3 
      Biblioteca.prestarLibro(Libro1, Usuario1); // Juan intenta tomar prestado el libro 1 (no disponible)
      Biblioteca.prestarLibro(Libro2, Usuario2); // María intenta tomar prestado el libro 2 (no disponible)

      // Método para devolver un libro
      Biblioteca.devolverLibro(Libro1, Usuario1); // Juan devuelve el libro 1
      Biblioteca.devolverLibro(Libro2, Usuario2); // María devuelve el libro 2
      Biblioteca.devolverLibro(Libro3, Usuario3); // Carlos devuelve el libro 3

      // Método para buscar un libro por título
      Libro libroBuscado = Biblioteca.buscarLibroPorTitulo("Cien Años de Soledad");
      if (libroBuscado != null) {
          System.out.println("\nLibro encontrado:");
          libroBuscado.mostrarInformacion();
      } else {
          System.out.println("\nLibro no encontrado.");
      } 

      // Método para buscar un libro por autor
      Libro libroPorAutor = Biblioteca.buscarLibroPorAutor("Miguel de Cervantes");  
      if (libroPorAutor != null) {
          System.out.println("\nLibro encontrado por autor:");
          libroPorAutor.mostrarInformacion();
      } else {
          System.out.println("\nLibro no encontrado por autor.");
      }

      // Método para buscar un usuario por ID
      Usuario usuarioBuscado = Biblioteca.buscarUsuario(2); // Buscar a María por su ID
      if (usuarioBuscado != null) {
          System.out.println("\nUsuario encontrado:");
          usuarioBuscado.mostrarInformacion();
      } else {
          System.out.println("\nUsuario no encontrado.");
      }

    

}
}