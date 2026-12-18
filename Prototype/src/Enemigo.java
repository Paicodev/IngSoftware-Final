// === DEMO EN VIVO (Deep Copy) ===
// Descomentar estos imports junto con la lista 'armas' para demostrar copia profunda:
// import java.util.ArrayList;
// import java.util.List;

public class Enemigo implements Prototipo<Enemigo> {
    private final String tipo;
    private final int vida;
    private int x;
    // === DEMO EN VIVO (Deep Copy) ===
    // private final List<String> armas = new ArrayList<>();

    public Enemigo(String tipo, int vida, int x) {
        this.tipo = tipo;
        this.vida = vida;
        this.x = x;
    }

    public Enemigo(Enemigo otro) {
        this.tipo = otro.tipo;
        this.vida = otro.vida;
        this.x = otro.x;
        // === DEMO EN VIVO (Deep Copy) ===
        // Copia profunda: crea una lista independiente en memoria (no comparte referencia con 'otro.armas').
        // this.armas.addAll(otro.armas);
    }

    public void setX(int x) {
        this.x = x;
    }

    // === DEMO EN VIVO (Deep Copy) ===
    // public void agregarArma(String arma) {
    //     this.armas.add(arma);
    // }

    @Override
    public Enemigo clonar() {
        return new Enemigo(this);
    }

    @Override
    public String toString() {
        return tipo + " (vida=" + vida + ", x=" + x + ")";
        // return tipo + " (vida=" + vida + ", x=" + x + ", armas=" + armas + ")";
    }
}
