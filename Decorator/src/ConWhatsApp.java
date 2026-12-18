// === DEMO EN VIVO ===
// Cambio típico: agregar un nuevo canal (WhatsApp) creando solo una subclase de NotificadorDecorator (OCP).
// Descomentar esta clase y el bloque en Main.java.

// public class ConWhatsApp extends NotificadorDecorator {
//     public ConWhatsApp(Notificador envuelto) {
//         super(envuelto);
//     }
//
//     @Override
//     public void enviar(String mensaje) {
//         super.enviar(mensaje);
//         System.out.println("WhatsApp: " + mensaje);
//     }
// }
