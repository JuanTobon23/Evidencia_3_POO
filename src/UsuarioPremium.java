public class UsuarioPremium extends Usuario {
    public UsuarioPremium(int id, String nombre, String apellido, int dni) {
        super(id, nombre, apellido, dni);
    }

    @Override
    protected int getLimitePrestamo() {
        return 5;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("Tipo de usuario: Premium");
        super.mostrarInformacion();
        System.out.println("Beneficio: acceso a prestamos extendidos.");
    }

    @Override
    public void informarSituacion() {
        System.out.print("[Premium] ");
        super.informarSituacion();
    }
}

