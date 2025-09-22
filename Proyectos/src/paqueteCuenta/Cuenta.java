package paqueteCuenta;

public class Cuenta {

    private String id;
    private String nombre;
    private int saldo = 0;

    // Constructor con id y nombre (saldo inicia en 0)
    public Cuenta(String id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    // Constructor con id, nombre y saldo inicial
    public Cuenta(String id, String nombre, int saldo) {
        this.id = id;
        this.nombre = nombre;
        this.saldo = saldo;
    }

    // Getters
    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public int getSaldo() {
        return saldo;
    }

    // Añadir dinero a la cuenta
    public int acreditar(int monto) {
        saldo += monto;
        return saldo;
    }

    // Retirar dinero de la cuenta
    public int debitar(int monto) {
        if (monto <= saldo) {
            saldo -= monto;
        } else {
            System.out.println("El monto excede el saldo disponible.");
        }
        return saldo;
    }

    // Transferir dinero a otra cuenta
    public int transferirA(Cuenta otraCuenta, int monto) {
        if (monto <= saldo) {
            this.saldo -= monto;
            otraCuenta.saldo += monto;
        } else {
            System.out.println("El monto excede el saldo disponible para transferir.");
        }
        return saldo;
    }

    @Override
    public String toString() {
        return "Cuenta[id=" + id + ",name=" + nombre + ",balance=" + saldo + "]";
    }
}
