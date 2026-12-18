public class Main {
    public static void main(String[] args) {
        RegistroEnemigos registro = new RegistroEnemigos();
        registro.registrar("orco", new Enemigo("Orco", 100, 0));

        Enemigo e1 = registro.obtenerClon("orco");
        e1.setX(50);

        Enemigo e2 = registro.obtenerClon("orco");
        e2.setX(120);

        System.out.println(e1);
        System.out.println(e2);

        // === DEMO EN VIVO ===
        // Cambio típico 1 (Nuevo prototipo en ejecución sin tocar RegistroEnemigos):
        // registro.registrar("dragon", new Enemigo("Dragón", 500, 0));
        // Enemigo d1 = registro.obtenerClon("dragon");
        // d1.setX(300);
        // System.out.println(d1);

        // Cambio típico 2 (Deep Copy de lista de armas): descomentar 'armas' en Enemigo.java y estas líneas:
        // e1.agregarArma("Hacha");
        // System.out.println("e1 con arma -> " + e1);
        // System.out.println("e2 intacto  -> " + e2);
    }
}
