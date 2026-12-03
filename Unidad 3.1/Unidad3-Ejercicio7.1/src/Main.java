public class Main {

    public static void main(String[] args) {

        ClienteCine cliente1 = new ClienteCine(
                "Lucho",
                27,
                true
        );

        ClienteCine cliente2 = new ClienteCine(
                "Juan",
                16,
                false
        );

        System.out.println("=== CLIENTE 1 ===");
        System.out.println("Nombre: " + cliente1.getNombre());
        System.out.println("¿Apto para mayores?: " +
                cliente1.esAptoParaFuncionMayores());
        System.out.println("¿Puede entrar a VIP?: " +
                cliente1.puedeAccederSalaVip());

        System.out.println("\n=== CLIENTE 2 ===");
        System.out.println("Nombre: " + cliente2.getNombre());
        System.out.println("¿Apto para mayores?: " +
                cliente2.esAptoParaFuncionMayores());
        System.out.println("¿Puede entrar a VIP?: " +
                cliente2.puedeAccederSalaVip());
    }
}