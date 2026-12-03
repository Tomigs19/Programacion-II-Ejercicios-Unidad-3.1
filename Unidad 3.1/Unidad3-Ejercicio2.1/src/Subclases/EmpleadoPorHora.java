package Subclases;

public class EmpleadoPorHora extends Empleado {

    double sueldoPorHora;
    int horaTrabajada;
    int precioHora;

    public EmpleadoPorHora (String nombre, int dni, String legajo, int precioHora, int horaTrabajada) {
        super (nombre, dni, legajo);
        this.precioHora = precioHora;
        this.horaTrabajada = horaTrabajada;
    }

    public void calcularSueldo () {
        sueldoPorHora = horaTrabajada * precioHora;

        System.out.println("======= PRESTACION DE SERVICIO =======");
        System.out.println("Nombre: " + getNombre());
        System.out.println("D N I : " + getDni());
        System.out.println("Legajo: " + getLegajo());
        System.out.println("Horas trabajadas: " + horaTrabajada);
        System.out.println("Total a cobrar: $" + sueldoPorHora);
        System.out.println("======================================");
    }
}
