public class Termostato {

    private double temperaturaActual;
    private String modoOperacion;

    public Termostato(double temperaturaActual, String modoOperacion) {

        if (temperaturaActual >= 15 && temperaturaActual <= 30) {
            this.temperaturaActual = temperaturaActual;
        } else {
            this.temperaturaActual = 20;
            System.out.println("Temperatura inicial inválida. Se establece en 20°C.");
        }

        this.modoOperacion = modoOperacion;
    }

    public void setTemperatura(double nuevaTemperatura) {

        if (nuevaTemperatura < 15 || nuevaTemperatura > 30) {
            System.out.println("Advertencia: la temperatura debe estar entre 15°C y 30°C.");
            return;
        }

        temperaturaActual = nuevaTemperatura;

        System.out.println("Temperatura establecida correctamente.");
    }

    public double getTemperatura() {
        return temperaturaActual;
    }

    public String getModoOperacion() {
        return modoOperacion;
    }

    public void setModoOperacion(String modoOperacion) {

        if (modoOperacion != null && !modoOperacion.isBlank()) {
            this.modoOperacion = modoOperacion;
        }
    }
}