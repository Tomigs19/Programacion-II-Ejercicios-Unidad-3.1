import Subclases.EmpleadoAsalariado;
import Subclases.EmpleadoPorHora;

public class Main {
    static void main(String[] args) {

        EmpleadoAsalariado empleado1 = new EmpleadoAsalariado(
                "Lucho",
                40123456,
                "AB123456",
                40000,
                28
        );

        empleado1.calcularSueldo();

        System.out.println(" ");

        EmpleadoPorHora empleado2 = new EmpleadoPorHora(
                "Tomas",
                45654321,
                "AC987546",
                4500,
                200
        );

        empleado2.calcularSueldo();
    }
}
