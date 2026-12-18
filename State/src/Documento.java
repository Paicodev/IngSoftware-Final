public class Documento {
    private EstadoDocumento estado = new Borrador();

    public void setEstado(EstadoDocumento estado) {
        this.estado = estado;
    }

    public void publicar() {
        estado.publicar(this);
    }
}
