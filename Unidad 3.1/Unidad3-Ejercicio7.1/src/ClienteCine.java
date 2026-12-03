public class ClienteCine {

    private String nombre;
    private int edad;
    private boolean tieneMembresiaVip;

    public ClienteCine(String nombre, int edad, boolean tieneMembresiaVip) {

        this.nombre = nombre;

        if (edad >= 0) {
            this.edad = edad;
        } else {
            this.edad = 0;
        }

        this.tieneMembresiaVip = tieneMembresiaVip;
    }

    public boolean esAptoParaFuncionMayores() {
        return edad >= 18;
    }

    public boolean puedeAccederSalaVip() {
        return edad >= 18 && tieneMembresiaVip;
    }

    public void setEdad(int edad) {

        if (edad < 0 || edad > 120) {
            System.out.println("Error: edad inválida.");
            return;
        }

        this.edad = edad;
    }

    public String getNombre() {
        return nombre;
    }
}