package Subclases;

public class EmpleadoAsalariado extends Empleado {

    double sueldoMensual;
    int diasTrabajados;
    int precioDia;

    public EmpleadoAsalariado (String nombre, int dni, String legajo, int precioDia, int diasTrabajados) {
        super (nombre, dni, legajo);
        this.precioDia = precioDia;
        this.diasTrabajados = diasTrabajados;
    }

    public void calcularSueldo () {
        sueldoMensual = diasTrabajados * precioDia;

        System.out.println("======= RECIBO DE SUELDO =======");
        System.out.println("Nombre: " + getNombre());
        System.out.println("D N I : " + getDni());
        System.out.println("Legajo: " + getLegajo());
        System.out.println("Dias trabajados: " + diasTrabajados);
        System.out.println("Total sueldo: $" + sueldoMensual);
        System.out.println("=================================");
    }
}
