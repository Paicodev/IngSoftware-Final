public class Main {
    public static void main(String[] args) {
        Notificador notificador = new ConSlack(
                new ConSMS(
                        new EmailNotificador()));

        notificador.enviar("Servidor caído");

        // === DEMO EN VIVO ===
        // Cambio típico: agregar WhatsApp sin modificar EmailNotificador, ConSMS ni ConSlack (OCP).
        // Descomentar ConWhatsApp.java y estas líneas:
        // Notificador notificadorCompleto = new ConWhatsApp(notificador);
        // notificadorCompleto.enviar("Alerta crítica con WhatsApp");
    }
}
