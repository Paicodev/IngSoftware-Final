public abstract class NotificadorDecorator implements Notificador {
    protected final Notificador envuelto;

    public NotificadorDecorator(Notificador envuelto) {
        this.envuelto = envuelto;
    }

    @Override
    public void enviar(String mensaje) {
        envuelto.enviar(mensaje);
    }
}
