public class Revision implements EstadoDocumento {
    @Override
    public void publicar(Documento documento) {
        System.out.println("Revisión aprobada -> Publicado.");
        documento.setEstado(new Publicado());
    }
}
