package herencia;
/*
 * Se aplicó herencia mediante extends.
 * Docente y Estudiante heredan de Persona.
 * Se sobrescribió el método mostrar().
 * Se utilizó super para reutilizar el método de la clase padre.
 *
 * Casos de prueba:
 * Crear un Docente y un Estudiante y mostrar sus datos.
 */

public class Persona {

    protected String nombre;
    protected int edad;

    public Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public void mostrar() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad);
    }
}



