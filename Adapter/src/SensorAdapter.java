public class SensorAdapter implements Termometro {
    private final SensorFahrenheit sensor;

    public SensorAdapter(SensorFahrenheit sensor) {
        this.sensor = sensor;
    }

    @Override
    public double obtenerCelsius() {
        double f = sensor.leerFahrenheit();
        return (f - 32) * 5 / 9;
    }
}
