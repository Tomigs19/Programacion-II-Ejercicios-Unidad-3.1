public class CuentaBancaria {

    /*
    1 — La Cuenta Bancaria Segura

Contexto En el desarrollo de software financiero, los datos sensibles como el saldo o el número de cuenta no deben
ser modificados libremente desde el exterior. El encapsulamiento permite proteger el estado interno de la cuenta mediante
el uso de modificadores de acceso privados y métodos validadores públicos.

Consigna Diseñar una clase en Java que gestione una cuenta bancaria asegurando que el saldo nunca sea negativo y que
los accesos se realicen exclusivamente a través de métodos controlados.

Desarrollo requerido

Definir la clase CuentaBancaria con atributos privados para el titular, el número de cuenta y el saldo actual.

Incorporar métodos de acceso públicos (getters y setters), aplicando validaciones estrictas en el método de depósito
y extracción para evitar montos negativos o extracciones mayores al saldo disponible.

Implementar un método adicional para consultar la información general de la cuenta respetando la ocultación de datos.

En el método main, instanciar la cuenta, probar operaciones válidas e inválidas (como extraer más dinero del que hay)
y mostrar los resultados por consola.
     */

    private String titular;
    private int numDeCuenta;
    private double saldo;

    CuentaBancaria (String titular, int numDeCuenta, double saldo) {
        this.titular = titular;
        this.numDeCuenta = numDeCuenta;
        this.saldo = saldo;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public int getNumDeCuenta() {
        return numDeCuenta;
    }

    public void setNumDeCuenta(int numDeCuenta) {
        this.numDeCuenta = numDeCuenta;
    }

    void depositar (double monto) {

        if (monto <= 0) {
            System.out.println("ERROR. EL MONTO DEBE SER MAYOR A 0.");
        }
        else {
            System.out.println("DEPOSITO REALIZADO CON EXITO.");
            setSaldo(monto + getSaldo());
            System.out.println("SALDO ACUTAL: " + getSaldo());
        }
    }

    void extraccion (double monto ) {

        if (monto <= 0) {
            System.out.println("ERROR. EL MONTO DEBE SER MAYOR A 0.");
        }
        else if (monto > saldo) {
            System.out.println("ERROR. SALDO INSUFICIENTE.");
        }
        else {
            System.out.println("EXTRACCION REALIZADA CON EXITO.");
            setSaldo(getSaldo() - monto);
            System.out.println("SALDO ACUTAL: " + getSaldo());
        }
    }
}
