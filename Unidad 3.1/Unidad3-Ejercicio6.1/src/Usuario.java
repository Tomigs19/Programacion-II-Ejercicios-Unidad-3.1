public class Usuario {

    private String nombreUsuario;
    private String email;
    private String password;

    public Usuario(String nombreUsuario, String email, String password) {
        this.nombreUsuario = nombreUsuario;
        this.email = email;
        this.password = password;
    }

    public boolean validarCredenciales(String passwordIngresada) {
        return password.equals(passwordIngresada);
    }

    public void cambiarPassword(String passwordActual, String nuevaPassword) {

        if (!password.equals(passwordActual)) {
            System.out.println("Error: la contraseña actual es incorrecta.");
            return;
        }

        if (nuevaPassword == null || nuevaPassword.isBlank()) {
            System.out.println("Error: la nueva contraseña no puede estar vacía.");
            return;
        }

        password = nuevaPassword;

        System.out.println("Contraseña cambiada correctamente.");
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public String getEmail() {
        return email;
    }
}