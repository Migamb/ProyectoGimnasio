package LOGIC.Strategy;

import DATA.Payment;

public interface PaymentStrategy {
    Payment procesarPago(double monto);
}