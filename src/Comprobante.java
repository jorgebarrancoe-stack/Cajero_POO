import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Comprobante {
    private String idTx;
    private String tipoOperacion;
    private LocalDateTime fechaHora;
    private String sucursal;
    private double valorRetiro;
    private double saldoResultante;

    public Comprobante(String idTx, String tipoOperacion, String sucursal,
                       double valorRetiro, double saldoResultante) {
        this.idTx = idTx;
        this.tipoOperacion = tipoOperacion;
        this.fechaHora = LocalDateTime.now();
        this.sucursal = sucursal;
        this.valorRetiro = valorRetiro;
        this.saldoResultante = saldoResultante;
    }

    public void imprimir() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        System.out.println(" COMPROBANTE");
        System.out.println("ID Transaccion : " + idTx);
        System.out.println("Operacion      : " + tipoOperacion);
        System.out.println("Fecha y hora   : " + fechaHora.format(formato));
        System.out.println("Cajero/Sucursal: " + sucursal);
        System.out.println("Valor retiro   : $" + valorRetiro);
        System.out.println("Saldo resultante: $" + saldoResultante);

    }
}