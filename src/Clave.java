public class Clave {

    private String clave;

    public Clave(String clave) {
        this.clave = clave;
    }

    public boolean validarClave(String claveIngresada) {

        if (clave.equals(claveIngresada)) {
            return true;
        } else {
            return false;
        }
    }
}