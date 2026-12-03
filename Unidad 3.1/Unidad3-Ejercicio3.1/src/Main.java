public class Main {

    public static void main(String[] args) {

        Termostato termostato = new Termostato(22, "Automático");

        System.out.println("=== TERMOSTATO INTELIGENTE ===");

        System.out.println("\nTemperatura actual: " +
                termostato.getTemperatura() + "°C");

        System.out.println("\n--- TEMPERATURA VÁLIDA ---");

        termostato.setTemperatura(25);

        System.out.println("Temperatura actual: " +
                termostato.getTemperatura() + "°C");

        System.out.println("\n--- TEMPERATURA INVÁLIDA ---");

        termostato.setTemperatura(35);

        System.out.println("Temperatura actual: " +
                termostato.getTemperatura() + "°C");

        System.out.println("\n--- OTRA TEMPERATURA INVÁLIDA ---");

        termostato.setTemperatura(10);

        System.out.println("Temperatura actual: " +
                termostato.getTemperatura() + "°C");
    }
}