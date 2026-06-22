package herencia;
/*
 * CuentaCorriente hereda de Cuenta.
 * Se sobrescribió retirar().
 * Se permite sobregiro usando un límite.
 *
 * Caso de prueba:
 * Retirar más dinero del saldo utilizando el sobregiro.
 */

public class Cuenta {

    protected double saldo;

    public Cuenta(double saldo) {
        this.saldo = saldo;
    }

    public void retirar(double monto) {

        if(monto <= saldo) {

            saldo -= monto;

            System.out.println("Retiro realizado.");

        } else {

            System.out.println("Fondos insuficientes.");
        }
    }
}
