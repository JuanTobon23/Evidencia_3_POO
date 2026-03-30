public class LibroFisico extends Libro {
    private String ubicacionEstante;

    public LibroFisico(int id, String titulo, String autor, String genero, int anioPublicacion, boolean disponibilidad, String ubicacionEstante) {
        super(id, titulo, autor, genero, anioPublicacion, disponibilidad);
        this.ubicacionEstante = ubicacionEstante;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("Tipo de material: Libro fisico");
        super.mostrarInformacion();
        System.out.println("Ubicacion en estante: " + ubicacionEstante);
    }
}

