package herencia;

public class Circulo extends Figura {
    private double radio;

    public Circulo(double radio) {
        this.radio = radio;
    }

    @Override
    public double calcularArea() {
        return Math.PI * radio * radio;
    }

    /*
     * Circulo hereda de Figura.
     * Se sobrescribió calcularArea() con su fórmula específica.
     *
     * Casos de prueba:
     * Crear un Circulo y calcular su área.
     */
}