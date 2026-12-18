public class RutaAuto implements EstrategiaRuta {
    @Override
    public void calcularRuta(String origen, String destino) {
        System.out.println("Ruta en auto de " + origen + " a " + destino);
    }
}
