public class main {
    static void main(String[] args) {

        CuentaBancaria cuenta1 = new CuentaBancaria(
                "Lucho",
                12345,
                100000
        );

        cuenta1.depositar(100000);
        System.out.println(" ");
        cuenta1.depositar(-1000);
        System.out.println(" ");
        cuenta1.extraccion(500000);
        System.out.println(" ");
        cuenta1.extraccion(50000);

    }
}
