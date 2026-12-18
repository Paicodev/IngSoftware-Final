public class TarjetaProxy implements Pago {
    private final CuentaBancaria cuenta;
    private final double limite;

    TarjetaProxy(CuentaBancaria cuenta, double limite) {
        this.cuenta = cuenta;
        this.limite = limite;
    }

    public void pagar(double monto) {
        // === DEMO EN VIVO ===
        // Cambio típico: agregar log de auditoría y/o validación de PIN sin modificar CuentaBancaria (OCP/SRP).
        // System.out.println("[AUDITORÍA] Intento de pago por $" + monto);
        // if (monto <= 0) {
        //     System.out.println("Rechazado: el monto debe ser mayor a 0.");
        //     return;
        // }
        if (monto > limite) {
            System.out.println("Rechazado: supera el limite de: $" + limite);
            return;
        }
        cuenta.pagar(monto);
    }
}
