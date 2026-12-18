public class Main {
    public static void main(String[] args) {
        Documento doc = new Documento();
        doc.publicar();
        doc.publicar();
        doc.publicar();

        // === DEMO EN VIVO ===
        // Cambio típico: agregar el estado Archivado.
        // Descomentar Archivado.java, la transición en Publicado.java y esta línea:
        // doc.publicar();
    }
}
