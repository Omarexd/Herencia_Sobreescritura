package herencia;
/*
 * Se aplicó herencia mediante extends.
 * ProductoPerecedero hereda de Producto.
 * Se agregó el método estaVencido().
 *
 * Casos de prueba:
 * Crear un producto perecedero y verificar si está vencido.
 */

public class Producto {

    protected String nombre;
    protected double precio;

    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public void mostrarInfo() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Precio: Q" + precio);
    }
}