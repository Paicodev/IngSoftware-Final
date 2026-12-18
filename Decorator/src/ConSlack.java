public class ConSlack extends NotificadorDecorator {
    public ConSlack(Notificador envuelto) {
        super(envuelto);
    }

    @Override
    public void enviar(String mensaje) {
        super.enviar(mensaje);
        System.out.println("Slack: " + mensaje);
    }
}
