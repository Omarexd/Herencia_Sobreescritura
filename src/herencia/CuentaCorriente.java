package herencia;

public class CuentaCorriente extends Cuenta {

    private double limiteSobregiro;

    public CuentaCorriente(
            double saldo,
            double limiteSobregiro) {

        super(saldo);

        this.limiteSobregiro = limiteSobregiro;
    }

    @Override
    public void retirar(double monto) {

        if(monto <= saldo + limiteSobregiro) {

            saldo -= monto;

            System.out.println(
                    "Retiro con sobregiro permitido.");
        }

        else {

            System.out.println(
                    "Excede limite de sobregiro.");
        }
    }
}