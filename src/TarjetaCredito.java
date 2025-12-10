public class TarjetaCredito extends MetodoPago{

    public TarjetaCredito(double saldoDisponible) {
        super(saldoDisponible);
    }

    @Override
    public void realizarPago(double monto) {
        if(saldoDisponible >= monto){
            saldoDisponible -= monto;
            System.out.println("\n--- Recibo transacción tarjeta de credito ---");
            System.out.println("Pago exitoso");
            System.out.println("El pago fue por: " + monto);
            System.out.println("El saldo ahora es: " + saldoDisponible);
        }else{
            System.out.println("Error al procesar la transacción");
        }
    }
}
