public class ControlVelocidad {

    private double velocidadActual;
    private double velocidadMaximaPermitida;

    public ControlVelocidad(double velocidadMaximaPermitida) {

        velocidadActual = 0;

        if (velocidadMaximaPermitida > 0) {
            this.velocidadMaximaPermitida = velocidadMaximaPermitida;
        } else {
            this.velocidadMaximaPermitida = 120;
        }
    }

    public void acelerar(double incremento) {

        if (incremento <= 0) {
            System.out.println("Error: el incremento debe ser mayor a cero.");
            return;
        }

        velocidadActual += incremento;

        if (velocidadActual > velocidadMaximaPermitida) {
            velocidadActual = velocidadMaximaPermitida;
        }

        System.out.println("Velocidad actual: " +
                velocidadActual + " km/h");
    }

    public void frenar(double decremento) {

        if (decremento <= 0) {
            System.out.println("Error: el decremento debe ser mayor a cero.");
            return;
        }

        velocidadActual -= decremento;

        if (velocidadActual < 0) {
            velocidadActual = 0;
        }

        System.out.println("Velocidad actual: " +
                velocidadActual + " km/h");
    }

    public double getVelocidadActual() {
        return velocidadActual;
    }
}