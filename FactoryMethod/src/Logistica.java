public abstract class Logistica {
    public void planificarEntrega() {
        Transporte t = crearTransporte();
        t.entregar();
    }

    protected abstract Transporte crearTransporte();
}
