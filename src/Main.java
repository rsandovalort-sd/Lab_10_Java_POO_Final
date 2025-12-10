//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        TarjetaCredito tarjetaCredito1 = new TarjetaCredito(1000000);
        PayPal payPal1 = new PayPal(500000);
        TransferenciaBancaria transferenciaBancaria1 = new TransferenciaBancaria(300000);

        tarjetaCredito1.realizarPago(500000);
        tarjetaCredito1.reembolsarPago(500000);


        payPal1.realizarPago(400000);
        payPal1.reembolsarPago(400000);

        transferenciaBancaria1.realizarPago(200000);
        transferenciaBancaria1.reembolsarPago(200000);

    }
}