import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);


        Cuenta cuenta = new Cuenta(
                "1002456789",
                "Cuenta de Ahorros"
        );


        Clave clave = new Clave("jorge");


        Cliente cliente = new Cliente("123456789", "Jorge", cuenta, clave);


        Cajero cajero = new Cajero(
                "CAJ-001",
                "Sucursal UniBankSalud"
        );

        System.out.println("");
        System.out.println("     BIENVENIDO A UNIBANKSALUD");
        System.out.println("");


        System.out.print("Ingrese su clave: ");
        String claveIngresada = scanner.nextLine();


        if (cliente.validarClave(claveIngresada)) {

            System.out.println("Clave correcta.");
            System.out.println("Bienvenido " + cliente.getNombre());

            System.out.println("Tipo de cuenta: "
                    + cliente.getCuenta().getTipoCuenta());

            System.out.println("Saldo actual: $"
                    + cliente.getCuenta().getSaldo());


            System.out.print("\nIngrese el valor a retirar: $");
            double valorRetiro = scanner.nextDouble();


            Comprobante comprobante =
                    cajero.realizarRetiro(cliente, valorRetiro);

            if (comprobante != null) {

                System.out.println("Retiro realizado correctamente.");

                comprobante.imprimir();

            } else {

                System.out.println("No se pudo realizar el retiro.");
            }

        } else {

            System.out.println("Clave incorrecta.");
        }

        scanner.close();
    }
}