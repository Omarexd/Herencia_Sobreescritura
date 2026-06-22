package herencia;

public class FacturaCredito extends Factura {
    private double recargo;
    private int cuotas;

    public FacturaCredito(int numero, Cliente cliente, double total, double recargo, int cuotas) {
        super(numero, cliente, total);
        this.recargo = recargo;
        this.cuotas = cuotas;
    }

    @Override
    public double calcularTotal() {
        double totalFinal = super.calcularTotal() + recargo;
        return Math.max(totalFinal, 0);
    }

    /*
     * FacturaCredito hereda de Factura.
     * Se sobrescribió calcularTotal() para aplicar recargo.
     * Se utilizó super para reutilizar el total base.
     *
     * Casos de prueba:
     * Crear una FacturaCredito y verificar el total con recargo.
     */
}
