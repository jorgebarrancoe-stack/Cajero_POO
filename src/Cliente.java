public class Cliente {

    private String id;
    private String nombre;
    private Cuenta cuenta;
    private Clave clave;

    public Cliente(String id, String nombre, Cuenta cuenta, Clave clave) {
        this.id = id;
        this.nombre = nombre;
        this.cuenta = cuenta;
        this.clave = clave;
    }

    public boolean validarClave(String claveIngresada) {
        return clave.equals(claveIngresada);
    }

    public Cuenta getCuenta() {
        return cuenta;
    }

    public String getNombre() {
        return nombre;
    }

    public String getId() {
        return id;
    }
}