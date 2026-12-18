public class Main {
    public static void main(String[] args) {
        Logistica logistica = new LogisticaTerrestre();
        logistica.planificarEntrega();

        logistica = new LogisticaMaritima();
        logistica.planificarEntrega();

        // === DEMO EN VIVO ===
        // Cambio típico: agregar transporte aéreo (Avion) sin tocar Logistica (OCP).
        // Descomentar Avion.java, LogisticaAerea.java y estas líneas:
        // logistica = new LogisticaAerea();
        // logistica.planificarEntrega();
    }
}
