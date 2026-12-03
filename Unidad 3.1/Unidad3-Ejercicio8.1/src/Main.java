public class Main {

    public static void main(String[] args) {

        Vehiculo vehiculo = new Vehiculo(
                "ABC123",
                "Toyota Corolla",
                50000
        );

        System.out.println("Kilometraje inicial: " +
                vehiculo.getKilometraje() + " km");

        System.out.println("\n--- TRAYECTO VÁLIDO ---");
        vehiculo.avanzar(120.5);

        System.out.println("\n--- OTRO TRAYECTO VÁLIDO ---");
        vehiculo.avanzar(50);

        System.out.println("\n--- TRAYECTO INVÁLIDO ---");
        vehiculo.avanzar(-30);

        System.out.println("\nKilometraje final: " +
                vehiculo.getKilometraje() + " km");
    }
}