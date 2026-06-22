package herencia;
/*
 * Libro es la clase base.
 * Contiene información general de un libro.
 *
 * Casos de prueba:
 * Crear un Libro y mostrar su información.
 */
public class Libro {
    protected String titulo;
    protected String autor;

    public Libro(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
    }

    public void mostrarInfo() {
        System.out.println("Título: " + titulo);
        System.out.println("Autor: " + autor);
    }

   
}
