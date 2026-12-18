public class PantallaTV implements Observador {
    @Override
    public void actualizar(double temperatura) {
        System.out.println("TV -> Temperatura actual: " + temperatura + "°C");
    }
}
