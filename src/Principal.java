import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);


        System.out.println("     BIENVENIDO A UNIBANKSALUD");
        System.out.println("Seleccione el tipo de cuenta:");
        System.out.println("1. Cuenta de Ahorros");
        System.out.println("2. Cuenta Corriente");

        System.out.print("Opción: ");
        int opcion = scanner.nextInt();

        scanner.nextLine();

        String tipoCuenta;

        if (opcion == 1) {
            tipoCuenta = "Cuenta de Ahorros";
        } else if (opcion == 2) {
            tipoCuenta = "Cuenta Corriente";
        } else {
            System.out.println("Opción no válida.");
            scanner.close();
            return;
        }


        Cuenta cuenta = new Cuenta(
                "1002456789",
                tipoCuenta
        );

        Clave clave = new Clave("jorg");

        Cliente cliente = new Cliente(
                "123456789",
                "Jorge",
                cuenta,
                clave
        );


        Cajero cajero = new Cajero(
                "CAJ-001",
                "UniBankSalud"
        );

        System.out.print("Ingrese su clave : ");
        String claveIngresada = scanner.nextLine();


        if (clave.validarClave(claveIngresada)) {

            System.out.println("\nClave correcta.");
            System.out.println("Bienvenido " + cliente.getNombre());

            System.out.println("Tipo de cuenta: "
                    + cliente.getCuenta().getTipoCuenta());

            System.out.println("Saldo: $"
                    + cliente.getCuenta().getSaldo());

            // PEDIR RETIRO
            System.out.print("\nIngrese el valor a retirar: $");
            double valorRetiro = scanner.nextDouble();

            Comprobante comprobante =
                    cajero.realizarRetiro(cliente, valorRetiro);

            if (comprobante != null) {
                comprobante.imprimir();
            }

        } else {

            System.out.println("Clave incorrecta.");
        }

        scanner.close();
    }
}