package herencia;

public class Main {

    public static void main(String[] args) {

        // 1 Persona, Docente, Estudiante
        Docente d = new Docente("Omar", 25, "Programacion");
        Estudiante e = new Estudiante("Luis", 20, "2025001");

        d.mostrar();
        System.out.println();
        e.mostrar();

        System.out.println("\n------------------");

        // 2 Cuenta y CuentaCorriente
        CuentaCorriente cc = new CuentaCorriente(500, 200);

        cc.retirar(600);
        System.out.println("Saldo actual: " + cc.saldo);

        System.out.println("\n------------------");

        // 3 Producto y ProductoPerecedero
        ProductoPerecedero p = new ProductoPerecedero(
                "Leche",
                25,
                "01/01/2024");

        p.mostrarInfo();
        System.out.println("¿Está vencido?: " + p.estaVencido());

        System.out.println("\n------------------");

        // 4 Transporte y Bus
        Bus b = new Bus(50, "Ruta Norte");

        System.out.println(b.descripcion());

        System.out.println("\n------------------");

        // 5 Empleado y Gerente
        Gerente g = new Gerente("Carlos", 5000, 1500);

        System.out.println("Salario gerente: " + g.calcularSalario());

        System.out.println("\n------------------");

        // 6 Animal y Perro
        Animal a = new Animal();
        Animal p1 = new Perro();

        a.hacerSonido();
        p1.hacerSonido();

        System.out.println("\n------------------");

        // 7 Vehiculo y Moto
        Moto m = new Moto("Yamaha", 120, 250);
        m.mostrarInfo();

        System.out.println("\n------------------");

        // 8 Figura y Rectangulo
        Figura r = new Rectangulo(10, 5);
        Figura c = new Circulo(3);

        System.out.println("Área rectángulo: " + r.calcularArea());
        System.out.println("Área círculo: " + c.calcularArea());

        System.out.println("\n------------------");

        // 9 Libro y LibroDigital
        LibroDigital ld = new LibroDigital("Java Básico", "Ana López", 5.5);
        ld.mostrarInfo();

        System.out.println("\n------------------");

        // 10 Sistema de facturación
        Cliente cli = new Cliente("Juan Pérez", "123456-7");

        Factura f1 = new FacturaContado(1, cli, 1000, 100);
        Factura f2 = new FacturaCredito(2, cli, 1000, 200, 3);

        f1.mostrarInfo();
        System.out.println("-----");
        f2.mostrarInfo();
    }
}