public class ComputadoraBuilder {
    private final String cpu;
    private final int ram;
    private String gpu = "Integrada";
    private int ssd = 256;
    private String placaWifi = "TP-Link";
    // === DEMO EN VIVO (opción 2: paso opcional nuevo sin romper builds existentes) ===
    // private boolean refrigeracionLiquida = false;

    public ComputadoraBuilder(String cpu, int ram) {
        this.cpu = cpu;
        this.ram = ram;
    }

    public ComputadoraBuilder conGpu(String gpu) {
        this.gpu = gpu;
        return this;
    }

    public ComputadoraBuilder conSsd(int ssd) {
        this.ssd = ssd;
        return this;
    }

    public ComputadoraBuilder conPlacaWifi(String placaWifi) {
        this.placaWifi = placaWifi;
        return this;
    }

    // === DEMO EN VIVO (opción 2) ===
    // public ComputadoraBuilder conRefrigeracion(boolean refrigeracionLiquida) {
    //     this.refrigeracionLiquida = refrigeracionLiquida;
    //     return this;
    // }

    public Computadora build() {
        return new Computadora(cpu, ram, gpu, ssd, placaWifi);
        // return new Computadora(cpu, ram, gpu, ssd, placaWifi, refrigeracionLiquida);
    }
}
