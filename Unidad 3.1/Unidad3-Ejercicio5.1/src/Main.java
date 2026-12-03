public class Main {

    public static void main(String[] args) {

        Producto producto = new Producto(
                "P001",
                "Teclado",
                25000,
                10
        );

        producto.mostrarInformacion();

        System.out.println("\n--- VENTA VÁLIDA ---");
        producto.registrarVenta(3);

        System.out.println("\n--- VENTA INVÁLIDA ---");
        producto.registrarVenta(20);

        System.out.println("\n--- INGRESO DE STOCK ---");
        producto.registrarIngresoStock(5);

        System.out.println("\n--- ESTADO FINAL ---");
        producto.mostrarInformacion();
    }
}