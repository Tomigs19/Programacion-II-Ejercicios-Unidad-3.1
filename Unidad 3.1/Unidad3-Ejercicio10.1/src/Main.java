public class Main {

    public static void main(String[] args) {

        BilleteraVirtual billetera = new BilleteraVirtual(
                "lucho.mp",
                50000,
                20000
        );

        System.out.println("=== BILLETERA VIRTUAL ===");

        System.out.println("\nSaldo inicial: $" +
                billetera.getSaldo());

        System.out.println("\n--- TRANSFERENCIA VÁLIDA ---");
        billetera.transferir(15000);

        System.out.println("\n--- SUPERA EL LÍMITE ---");
        billetera.transferir(25000);

        System.out.println("\n--- SUPERA EL SALDO ---");
        billetera.transferir(100000);

        System.out.println("\n--- ACTUALIZAR LÍMITE ---");
        billetera.actualizarLimiteDiario(
                "lucho.mp",
                30000
        );

        System.out.println("\n--- NUEVA TRANSFERENCIA ---");
        billetera.transferir(25000);

        System.out.println("\n=== ESTADO FINAL ===");

        System.out.println("Saldo: $" +
                billetera.getSaldo());

        System.out.println("Límite diario: $" +
                billetera.getLimiteDiarioTransferencia());
    }
}