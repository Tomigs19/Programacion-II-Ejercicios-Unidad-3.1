public class BilleteraVirtual {

    private String alias;
    private double saldo;
    private double limiteDiarioTransferencia;

    public BilleteraVirtual(
            String alias,
            double saldo,
            double limiteDiarioTransferencia
    ) {

        this.alias = alias;

        if (saldo >= 0) {
            this.saldo = saldo;
        } else {
            this.saldo = 0;
        }

        if (limiteDiarioTransferencia > 0) {
            this.limiteDiarioTransferencia = limiteDiarioTransferencia;
        } else {
            this.limiteDiarioTransferencia = 10000;
        }
    }

    public void transferir(double monto) {

        if (monto <= 0) {
            System.out.println("Error: el monto debe ser mayor a cero.");
            return;
        }

        if (monto > saldo) {
            System.out.println("Error: saldo insuficiente.");
            return;
        }

        if (monto > limiteDiarioTransferencia) {
            System.out.println("Error: se supera el límite diario de transferencia.");
            return;
        }

        saldo -= monto;

        System.out.println("Transferencia realizada correctamente.");
    }

    public void actualizarLimiteDiario(
            String aliasIngresado,
            double nuevoLimite
    ) {

        if (!alias.equals(aliasIngresado)) {
            System.out.println("Error: no tiene autorización para modificar el límite.");
            return;
        }

        if (nuevoLimite <= 0) {
            System.out.println("Error: el límite debe ser mayor a cero.");
            return;
        }

        limiteDiarioTransferencia = nuevoLimite;

        System.out.println("Límite diario actualizado correctamente.");
    }

    public double getSaldo() {
        return saldo;
    }

    public double getLimiteDiarioTransferencia() {
        return limiteDiarioTransferencia;
    }
}