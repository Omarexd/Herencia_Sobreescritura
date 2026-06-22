package herencia;
/*
 * Vehiculo es la clase base del sistema de herencia.
 * Contiene atributos comunes que serán reutilizados por las clases hijas.
 *
 * Casos de prueba:
 * Crear un Vehiculo y llamar a mostrarInfo().
 */
public class Vehiculo {
    protected String marca;
    protected double velocidad;

    public Vehiculo(String marca, double velocidad) {
        this.marca = marca;
        this.velocidad = velocidad;
    }

    public void mostrarInfo() {
        System.out.println("Marca: " + marca);
        System.out.println("Velocidad: " + velocidad + " km/h");
    }

 
}