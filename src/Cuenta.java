public class Cuenta {

    private String numeroCuenta;
    private double saldo;
    private String tipoCuenta;

    public Cuenta(String numeroCuenta, String tipoCuenta) {
        this.numeroCuenta = numeroCuenta;
        this.tipoCuenta = tipoCuenta;
        this.saldo = 435000;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public double getSaldo() {
        return saldo;
    }

    public String getTipoCuenta() {
        return tipoCuenta;
    }

    public boolean retirar(double valor) {

        if (valor < 20000) {
            System.out.println("Error: El retiro mínimo es $20.000");
            return false;
        }

        if (valor > 400000) {
            System.out.println("Error: El retiro máximo es $400.000");
            return false;
        }

        if (valor > saldo) {
            System.out.println("Error: Saldo insuficiente");
            return false;
        }

        saldo -= valor;
        return true;
    }
}