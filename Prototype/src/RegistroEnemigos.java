import java.util.HashMap;
import java.util.Map;

public class RegistroEnemigos {
    private final Map<String, Enemigo> catalogo = new HashMap<>();

    public void registrar(String clave, Enemigo prototipo) {
        catalogo.put(clave, prototipo);
    }

    public Enemigo obtenerClon(String clave) {
        Enemigo base = catalogo.get(clave);
        if (base == null) {
            throw new IllegalArgumentException("Prototipo inexistente: " + clave);
        }
        return base.clonar();
    }
}
