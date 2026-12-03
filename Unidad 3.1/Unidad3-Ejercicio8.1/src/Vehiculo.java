public class Vehiculo {

    private String patente;
    private String modelo;
    private double kilometrajeAcumulado;

    public Vehiculo(String patente, String modelo, double kilometrajeInicial) {

        this.patente = patente;
        this.modelo = modelo;

        if (kilometrajeInicial >= 0) {
            kilometrajeAcumulado = kilometrajeInicial;
        } else {
            kilometrajeAcumulado = 0;
        }
    }

    public void avanzar(double kilometros) {

        if (kilometros <= 0) {
            System.out.println("Error: los kilómetros deben ser mayores a cero.");
            return;
        }

        kilometrajeAcumulado += kilometros;

        System.out.println("Trayecto registrado correctamente.");
    }

    public double getKilometraje() {
        return kilometrajeAcumulado;
    }

    public String getPatente() {
        return patente;
    }

    public String getModelo() {
        return modelo;
    }
}