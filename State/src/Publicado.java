public class Publicado implements EstadoDocumento {
    @Override
    public void publicar(Documento documento) {
        System.out.println("Ya está publicado, no cambia de estado.");

        // === DEMO EN VIVO ===
        // Descomentar Archivado.java y estas líneas (comentando el println de arriba) para agregar la transición Publicado -> Archivado:
        // System.out.println("Publicado -> pasado a Archivado.");
        // documento.setEstado(new Archivado());
    }
}
