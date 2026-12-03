public class Main {

    public static void main(String[] args) {

        Estudiante estudiante = new Estudiante(
                "12345",
                "Lucho"
        );

        System.out.println("=== REGISTRO DE ALUMNO ===");

        System.out.println("Alumno: " + estudiante.getNombre());
        System.out.println("Legajo: " + estudiante.getLegajo());


        System.out.println("\n--- AGREGANDO NOTAS VÁLIDAS ---");

        estudiante.agregarNota(8);
        estudiante.agregarNota(7.5);
        estudiante.agregarNota(9);
        estudiante.agregarNota(6);


        System.out.println("\n--- AGREGANDO NOTAS INVÁLIDAS ---");

        estudiante.agregarNota(12);
        estudiante.agregarNota(-2);


        System.out.println("\n--- PROMEDIO FINAL ---");

        System.out.println(
                "Promedio: " + estudiante.calcularPromedio()
        );
    }
}