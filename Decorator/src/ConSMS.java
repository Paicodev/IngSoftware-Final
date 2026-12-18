public class ConSMS extends NotificadorDecorator {
    public ConSMS(Notificador envuelto) {
        super(envuelto);
    }

    @Override
    public void enviar(String mensaje) {
        super.enviar(mensaje);
        System.out.println("SMS: " + mensaje);
    }
}
