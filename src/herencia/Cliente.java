package herencia;
/*
 * Cliente representa la información del cliente.
 * Se aplica encapsulamiento con atributos privados.
 *
 * Casos de prueba:
 * Crear un Cliente y obtener sus datos con getters.
 */
public class Cliente {
    private String nombre;
    private String nit;

    public Cliente(String nombre, String nit) {
        this.nombre = nombre;
        this.nit = nit;
    }

    public String getNombre() {
        return nombre;
    }

    public String getNit() {
        return nit;
    }

  
}
