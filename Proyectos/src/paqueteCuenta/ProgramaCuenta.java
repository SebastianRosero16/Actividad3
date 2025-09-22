package paqueteCuenta;

public class ProgramaCuenta {

    public static void main(String[] args) {
        // Crear dos cuentas
        Cuenta c1 = new Cuenta("C001", "Sebastián", 1000);
        Cuenta c2 = new Cuenta("C002", "Juan", 500);

        // Mostrar información inicial
        System.out.println(c1);
        System.out.println(c2);

        // Acreditar dinero
        System.out.println("\nAcreditando 300 a la cuenta de Sebastián...");
        c1.acreditar(300);
        System.out.println(c1);

        // Debitar dinero
        System.out.println("\nDebitando 200 a la cuenta de Juan...");
        c2.debitar(200);
        System.out.println(c2);

        // Intentar retirar más de lo que hay
        System.out.println("\nIntentando retirar 2000 de la cuenta de Sebastián...");
        c1.debitar(2000);
        System.out.println(c1);

        // Transferencia entre cuentas
        System.out.println("\nTransfiriendo 400 de Sebastián a Juan...");
        c1.transferirA(c2, 400);
        System.out.println(c1);
        System.out.println(c2);
    }
}
