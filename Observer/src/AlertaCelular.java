public class AlertaCelular implements Observador {
    @Override
    public void actualizar(double temperatura) {
        if (temperatura > 35) {
            System.out.println("ALERTA CELULAR -> Calor extremo: " + temperatura + "°C");
        }
    }
}
