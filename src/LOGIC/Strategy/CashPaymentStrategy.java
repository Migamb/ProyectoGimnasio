package LOGIC.Strategy;

import DATA.Payment;

public class CashPaymentStrategy implements PaymentStrategy {

    @Override
    public Payment procesarPago(double monto) {
        return new Payment(monto, "Efectivo", "Paid");
    }
}