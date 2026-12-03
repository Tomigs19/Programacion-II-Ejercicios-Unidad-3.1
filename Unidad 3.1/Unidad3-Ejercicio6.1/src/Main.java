public class Main {

    public static void main(String[] args) {

        Usuario usuario = new Usuario(
                "lucho",
                "lucho@email.com",
                "1234"
        );

        System.out.println("=== VALIDACIÓN DE USUARIO ===");

        System.out.println("\nLogin con contraseña correcta:");
        System.out.println(usuario.validarCredenciales("1234"));

        System.out.println("\n--- CAMBIO ERRÓNEO ---");
        usuario.cambiarPassword("0000", "nuevaClave");

        System.out.println("\n--- CAMBIO CORRECTO ---");
        usuario.cambiarPassword("1234", "nuevaClave");

        System.out.println("\nLogin con contraseña anterior:");
        System.out.println(usuario.validarCredenciales("1234"));

        System.out.println("\nLogin con contraseña nueva:");
        System.out.println(usuario.validarCredenciales("nuevaClave"));
    }
}