public class Empleado {

    private String nombre;
    private int dni;
    private String legajo;

    public Empleado (String nombre, int dni, String legajo) {

        this.nombre = nombre;
        this.dni = dni;
        this.legajo = legajo;

    }

    public int getDni() {
        return dni;
    }

    public String getNombre() {
        return nombre;
    }

    public String getLegajo() {
        return legajo;
    }
}


