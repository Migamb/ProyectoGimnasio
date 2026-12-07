package LOGIC.Strategy;

import DATA.Payment;

public class DebitCardPaymentStrategy implements PaymentStrategy {

    @Override
    public Payment procesarPago(double monto) {
        return new Payment(monto, "Tarjeta (Debito)", "Paid");
    }
}