import java.time.LocalDate;
public class Prestamo {
    // Atributos de la clase Prestamo
    private int idPrestamo;
    private LocalDate fechaPrestamo;
    private LocalDate fechaDevolucion;
    private LocalDate fechalimite;

    // Constructor de la clase Prestamo
public Prestamo(int idPrestamo, LocalDate fechaPrestamo, LocalDate fechaDevolucion, LocalDate fechalimite) {
    this.idPrestamo = idPrestamo;
    this.fechaPrestamo = fechaPrestamo;
    this.fechaDevolucion = fechaDevolucion;
    this.fechalimite = fechalimite;
}

// Método para registrar la devolución del libro
public void registrarDevolución(LocalDate fechaDevolucion) {
    this.fechaDevolucion = fechaDevolucion;
}

// Método para verificar si el préstamo está vencido
public boolean estaVencido(){
return LocalDate.now().isAfter(this.fechalimite);

}

// Método para calcular los días restantes para la fecha límite de devolución
public int diasRestantes(){
    if (estaVencido()) {
        return 0; // El préstamo ya está vencido
    } else {
        return (int) LocalDate.now().until(this.fechalimite).getDays();
    }       
}

 // Metodo para mostrar los detalles del préstamo
public void mostrarDetalles() {
    System.out.println("ID Préstamo: " + this.idPrestamo); 
    System.out.println("Fecha: " + this.fechaPrestamo);    
    System.out.println("Fecha Devolución: " + this.fechaDevolucion);
    System.out.println("Fecha Límite: " + this.fechalimite);
}

}


