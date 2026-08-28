public class Cajero {

    private String idCajero;
    private String ubicacion;
    private int retirosHoy;

    public Cajero(String idCajero, String ubicacion) {
        this.idCajero = idCajero;
        this.ubicacion = ubicacion;
        this.retirosHoy = 0;
    }

    public Comprobante realizarRetiro(Cliente cliente, double valor) {

        boolean retiroExitoso = cliente.getCuenta().retirar(valor);

        if (!retiroExitoso) {
            return null;
        }

        retirosHoy++;

        return new Comprobante(
                "TX-" + System.currentTimeMillis(),
                "RETIRO",
                ubicacion,
                valor,
                cliente.getCuenta().getSaldo()
        );
    }

    public String getIdCajero() {
        return idCajero;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public int getRetirosHoy() {
        return retirosHoy;
    }
}