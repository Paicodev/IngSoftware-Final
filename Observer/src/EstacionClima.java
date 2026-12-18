import java.util.ArrayList;
import java.util.List;

public class EstacionClima {
    private final List<Observador> observadores = new ArrayList<>();
    private double temperatura;

    public void suscribir(Observador observador) {
        observadores.add(observador);
    }

    public void desuscribir(Observador observador) {
        observadores.remove(observador);
    }

    public void setTemperatura(double nuevaTemperatura) {
        this.temperatura = nuevaTemperatura;
        notificar();
    }

    private void notificar() {
        for (Observador o : observadores) {
            o.actualizar(temperatura);
        }
    }
}
