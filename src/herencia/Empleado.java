package herencia;
/*
 * Gerente hereda de Empleado.
 * Se sobrescribió calcularSalario().
 * Se utilizó super para reutilizar el salario base.
 *
 * Casos de prueba:
 * Crear un Gerente y calcular salario total.
 */

public class Empleado {

    protected String nombre;
    protected double salario;

    public Empleado(
            String nombre,
            double salario) {

        this.nombre = nombre;
        this.salario = salario;
    }

    public double calcularSalario() {

        return salario;
    }
}
