package DATA;

public class Payment {

    private double amount;
    private String paymentMethod;
    private String status;

    public Payment() {
    }

    public Payment(double amount, String paymentMethod, String status) {
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.status = status;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }


    public static double calculateTotalGenerated() {
        return new CustomerDAO().calculateTotalGenerated();
    }
}
