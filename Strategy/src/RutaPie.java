public class RutaPie implements EstrategiaRuta {
    @Override
    public void calcularRuta(String origen, String destino) {
        System.out.println("Ruta a pie de " + origen + " a " + destino);
    }
}
