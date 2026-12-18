public class Main {
    public static void main(String[] args) {
        EstacionClima estacion = new EstacionClima();
        estacion.suscribir(new PantallaTV());
        estacion.suscribir(new AlertaCelular());

        estacion.setTemperatura(28.0);
        estacion.setTemperatura(38.5);

        // === DEMO EN VIVO ===
        // Cambio típico: agregar un nuevo observador (RegistroLog) en ejecución sin tocar EstacionClima (OCP).
        // Descomentar RegistroLog.java y estas líneas:
        // estacion.suscribir(new RegistroLog());
        // estacion.setTemperatura(40.2);
    }
}
