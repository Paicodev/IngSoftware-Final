public interface Observador {
    void actualizar(double temperatura);

    // === DEMO EN VIVO (alternativa: observar otra métrica, ej. humedad) ===
    // void actualizar(double temperatura, double humedad);
}
