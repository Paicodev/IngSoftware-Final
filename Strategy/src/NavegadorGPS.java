public class NavegadorGPS {
    private EstrategiaRuta estrategia;

    public void setEstrategia(EstrategiaRuta estrategia) {
        this.estrategia = estrategia;
    }

    public void ir(String origen, String destino) {
        if (estrategia == null) {
            throw new IllegalStateException("Debe seleccionar una estrategia de ruta.");
        }
        estrategia.calcularRuta(origen, destino);
    }
}
