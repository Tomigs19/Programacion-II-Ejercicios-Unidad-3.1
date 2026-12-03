public class Main {

    public static void main(String[] args) {

        ControlVelocidad control = new ControlVelocidad(120);

        System.out.println("=== CONTROL DE VELOCIDAD ===");

        System.out.println("\n--- ACELERANDO ---");
        control.acelerar(80);

        System.out.println("\n--- ACELERANDO MÁS ---");
        control.acelerar(100);

        System.out.println("\n--- FRENANDO ---");
        control.frenar(50);

        System.out.println("\n--- FRENADO EXTREMO ---");
        control.frenar(200);

        System.out.println("\nVelocidad final: " +
                control.getVelocidadActual() + " km/h");
    }
}