package LOGIC.Strategy;

import DATA.Payment;

public class CreditCardPaymentStrategy implements PaymentStrategy {

    @Override
    public Payment procesarPago(double monto) {
        return new Payment(monto, "Tarjeta (Credito)", "Paid");
    }
}