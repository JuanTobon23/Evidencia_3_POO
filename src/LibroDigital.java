public class LibroDigital extends Libro {
    private int licenciasDisponibles;

    public LibroDigital(int id, String titulo, String autor, String genero, int anioPublicacion, int licenciasDisponibles) {
        super(id, titulo, autor, genero, anioPublicacion, licenciasDisponibles > 0);
        this.licenciasDisponibles = licenciasDisponibles;
    }

    @Override
    public boolean estaDisponible() {
        return licenciasDisponibles > 0;
    }

    @Override
    public void actualizarDisponibilidad(boolean disponibilidad) {
        if (!disponibilidad) {
            if (licenciasDisponibles > 0) {
                licenciasDisponibles--;
            }
        } else {
            licenciasDisponibles++;
        }
        super.actualizarDisponibilidad(estaDisponible());
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("Tipo de material: Libro digital");
        super.mostrarInformacion();
        System.out.println("Licencias disponibles: " + licenciasDisponibles);
    }
}

