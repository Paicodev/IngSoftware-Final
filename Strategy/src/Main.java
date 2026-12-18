public class Main {
    public static void main(String[] args) {
        NavegadorGPS gps = new NavegadorGPS();

        gps.setEstrategia(new RutaAuto());
        gps.ir("Casa", "Facultad");

        gps.setEstrategia(new RutaPie());
        gps.ir("Casa", "Facultad");

        // === DEMO EN VIVO ===
        // Cambio típico: agregar ruta en bicicleta sin modificar NavegadorGPS (OCP).
        // Descomentar RutaBici.java y estas líneas:
        // gps.setEstrategia(new RutaBici());
        // gps.ir("Casa", "Facultad");
    }
}
