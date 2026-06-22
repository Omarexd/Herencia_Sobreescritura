package herencia;
/*
 * Bus hereda de Transporte.
 * Se sobrescribió descripcion().
 * Se utilizó super para reutilizar atributos.
 *
 * Casos de prueba:
 * Crear un Bus y mostrar su descripción.
 */

public class Transporte {

    protected int capacidad;

    public Transporte(int capacidad) {
        this.capacidad = capacidad;
    }

    public String descripcion() {

        return "Capacidad: "
                + capacidad
                + " pasajeros";
    }
}
