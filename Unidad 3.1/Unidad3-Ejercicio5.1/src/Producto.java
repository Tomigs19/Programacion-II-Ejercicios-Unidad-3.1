public class Producto {

    private String codigo;
    private String nombre;
    private double precio;
    private int stock;

    public Producto(String codigo, String nombre, double precio, int stock) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;

        if (stock >= 0) {
            this.stock = stock;
        } else {
            this.stock = 0;
        }
    }

    public int getStock() {
        return stock;
    }

    public void registrarIngresoStock(int cantidad) {

        if (cantidad <= 0) {
            System.out.println("Error: la cantidad debe ser mayor a cero.");
            return;
        }

        stock += cantidad;

        System.out.println("Stock ingresado correctamente.");
    }

    public void registrarVenta(int cantidad) {

        if (cantidad <= 0) {
            System.out.println("Error: la cantidad debe ser mayor a cero.");
            return;
        }

        if (cantidad > stock) {
            System.out.println("Error: stock insuficiente.");
            return;
        }

        stock -= cantidad;

        System.out.println("Venta realizada correctamente.");
    }

    public void mostrarInformacion() {

        System.out.println("Código: " + codigo);
        System.out.println("Nombre: " + nombre);
        System.out.println("Precio: $" + precio);
        System.out.println("Stock actual: " + stock);
    }
}