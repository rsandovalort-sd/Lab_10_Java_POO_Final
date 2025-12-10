
abstract class MetodoPago implements Pago {
    protected double saldoDisponible;

    public MetodoPago(double saldoDisponible) {
        this.saldoDisponible = saldoDisponible;
    }

    @Override
    public void reembolsarPago(double monto){
        saldoDisponible += monto;
        System.out.println("\n=======================================");
        System.out.println("REEMBOLSO");
        System.out.println("Reembolso realizado: $" + monto);
        System.out.println("Saldo actualizado: $" + saldoDisponible);
    };

    @Override
    public void realizarPago(double monto){
        System.out.println("Pago realizado");
    }

}



