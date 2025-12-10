public class PayPal extends MetodoPago{

    public PayPal(double saldoDisponible) {
        super(saldoDisponible);
    }


    @Override
    public void realizarPago(double monto) {
        double comision = monto * 0.02;
        double total = monto + comision;
        if (saldoDisponible >= total) {
            saldoDisponible -= total;
            System.out.println("\n--- Recibo transacción PayPal ---");
            System.out.println("Pago exitoso");
            System.out.println("Pago con PayPal: " + total + " (Comisión: " + comision + ")");
            System.out.println("El saldo ahora es: " + saldoDisponible);
        }
        else{
            System.out.println("Error al procesar la transacción");
        }
    }
}
