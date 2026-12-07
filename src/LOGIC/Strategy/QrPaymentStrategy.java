package LOGIC.Strategy;

import DATA.Payment;

public class QrPaymentStrategy implements PaymentStrategy {

    @Override
    public Payment procesarPago(double monto) {
        return new Payment(monto, "Qr (Yape o Plin)", "Paid");
    }
}