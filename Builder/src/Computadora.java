public class Computadora {
    private final String cpu;
    private final int ram;
    private final String gpu;
    private final int ssd;
    private final String placaWifi;
    // === DEMO EN VIVO (opción 2: nuevo atributo opcional) ===
    // private final boolean refrigeracionLiquida;

    Computadora(String cpu, int ram, String gpu, int ssd, String placaWifi) {
        this.cpu = cpu;
        this.ram = ram;
        this.gpu = gpu;
        this.ssd = ssd;
        this.placaWifi = placaWifi;
    }

    // === DEMO EN VIVO (opción 2) ===
    // Reemplazar el constructor de arriba o sumar boolean refrigeracionLiquida:
    // Computadora(String cpu, int ram, String gpu, int ssd, String placaWifi, boolean refrigeracionLiquida) { ... }

    @Override
    public String toString() {
        return cpu + " | RAM: " + ram + "GB | GPU: " + gpu + " | SSD: " + ssd + "GB";
        // + " | Refrig. líquida: " + refrigeracionLiquida;
    }
}
