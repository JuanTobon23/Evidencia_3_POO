public class UsuarioRegular extends Usuario {
    public UsuarioRegular(int id, String nombre, String apellido, int dni) {
        super(id, nombre, apellido, dni);
    }

    @Override
    protected int getLimitePrestamo() {
        return 3;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("Tipo de usuario: Regular");
        super.mostrarInformacion();
    }

    @Override
    public void informarSituacion() {
        System.out.print("[Regular] ");
        super.informarSituacion();
    }
}

