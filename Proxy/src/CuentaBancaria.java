public class CuentaBancaria implements Pago {
    private double saldo;

    CuentaBancaria(double saldo) {
        this.saldo = saldo;
    }

    public void pagar(double monto) {
        saldo = saldo - monto;
        System.out.println("Pagado $" + monto + " | Saldo: $ " + saldo);
    }
}
