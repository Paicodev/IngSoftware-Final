public class Main {
    public static void main(String[] args) {
        Computadora gamer = new ComputadoraBuilder("Ryzen 7", 16)
                .conGpu("RTX 4060")
                .conSsd(1000)
                .build();

        Computadora oficina = new ComputadoraBuilder("Intel i5", 8)
                .build();

        System.out.println(gamer);
        System.out.println(oficina);

        // === DEMO EN VIVO ===
        // Opción 1 (Preset con Director): descomentar DirectorComputadora.java y estas líneas:
        // Computadora presetGamer = DirectorComputadora.crearPcGamer();
        // System.out.println("Preset Director -> " + presetGamer);

        // Opción 2 (Nuevo atributo opcional): descomentar refrigeracionLiquida en Computadora y ComputadoraBuilder:
        // Computadora workstation = new ComputadoraBuilder("Ryzen 9", 64)
        //         .conGpu("RTX 4090")
        //         .conSsd(2000)
        //         .conRefrigeracion(true)
        //         .build();
        // System.out.println(workstation);
    }
}
