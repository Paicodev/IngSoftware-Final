public class Main {
    public static void main(String[] args) {
        Termometro termometro = new SensorAdapter(new SensorFahrenheit());
        System.out.println("Temperatura: " + termometro.obtenerCelsius() + " °C");

        // === DEMO EN VIVO ===
        // Cambio típico: agregar un sensor en Kelvin sin tocar Termometro ni SensorAdapter.
        // Descomentar SensorKelvin.java, SensorKelvinAdapter.java y estas líneas:
        // Termometro termometroKelvin = new SensorKelvinAdapter(new SensorKelvin());
        // System.out.println("Temperatura (desde Kelvin): " + termometroKelvin.obtenerCelsius() + " °C");
    }
}
