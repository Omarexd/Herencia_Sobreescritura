package herencia;

public class ProductoPerecedero extends Producto {

    private String fechaVencimiento;

    public ProductoPerecedero(
            String nombre,
            double precio,
            String fechaVencimiento) {

        super(nombre, precio);
        this.fechaVencimiento = fechaVencimiento;
    }

    public boolean estaVencido() {

        // Simulación simple
        return fechaVencimiento.equals("01/01/2024");
    }

    @Override
    public void mostrarInfo() {

        super.mostrarInfo();

        System.out.println(
                "Fecha de vencimiento: "
                + fechaVencimiento);
    }
}
