public class Borrador implements EstadoDocumento {
    @Override
    public void publicar(Documento documento) {
        System.out.println("Borrador -> enviado a Revisión.");
        documento.setEstado(new Revision());
    }
}
