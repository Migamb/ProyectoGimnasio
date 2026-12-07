package DATA;

import java.time.LocalDate;

public class Membership {

    private String type;
    private LocalDate startDate;
    private int durationDays;
    private double cost;
    private Payment paymentData;
    private String extras = "Ninguno";

    public Membership() {
    }

    public Membership(String type, LocalDate startDate,
            int durationDays, double cost, Payment paymentData) {
        this.type = type;
        this.startDate = startDate;
        this.durationDays = durationDays;
        this.cost = cost;
        this.paymentData = paymentData;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public int getDurationDays() {
        return durationDays;
    }

    public void setDurationDays(int durationDays) {
        this.durationDays = durationDays;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public Payment getPaymentData() {
        return paymentData;
    }

    public void setPaymentData(Payment paymentData) {
        this.paymentData = paymentData;
    }

    public String getExtras() {
        return extras;
    }

    public void setExtras(String extras) {
        this.extras = extras;
    }

    public LocalDate calculateEndDate() {
        return startDate.plusDays(durationDays);
    }

    public boolean isExpired() {
        return calculateEndDate().isBefore(LocalDate.now());
    }
}
