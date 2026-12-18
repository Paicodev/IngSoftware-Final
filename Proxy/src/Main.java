public class Main {
    public static void main(String[] args) {
        Pago tarjeta = new TarjetaProxy(new CuentaBancaria(50000), 10000);

        tarjeta.pagar(4000);
        tarjeta.pagar(15000);

        // === DEMO EN VIVO ===
        // Descomentar el log de auditoría y la validación de monto en TarjetaProxy.java,
        // y probar un pago inválido sin tocar CuentaBancaria:
        // tarjeta.pagar(-500);
    }
}