public class TransferenciaBancaria extends  MetodoPago {

    public TransferenciaBancaria(double saldoDisponible) {
        super(saldoDisponible);
    }

    @Override
    public void realizarPago(double monto) {
        final double comision = 5;
        double total = monto + comision;
        if (saldoDisponible >= total) {
            saldoDisponible -= total;
            System.out.println("\n--- Recibo transacción transferencia bancaria ---");
            System.out.println("Pago exitoso");
            System.out.println("Pago con PayPal: " + total + " (Comisión: " + comision + ")");
            System.out.println("El saldo ahora es: " + saldoDisponible);
        }
        else{
            System.out.println("Error al procesar la transacción");
        }
    }
}
