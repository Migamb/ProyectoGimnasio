package LOGIC.Decorator;

import DATA.Membership;
import DATA.Payment;
import java.time.LocalDate;

public abstract class MembershipDecorator extends Membership {

    protected final Membership matriculaEnvuelta;

    public MembershipDecorator(Membership matriculaEnvuelta) {
        this.matriculaEnvuelta = matriculaEnvuelta;
    }

    @Override
    public String getType() {
        return matriculaEnvuelta.getType();
    }

    @Override
    public void setType(String type) {
        matriculaEnvuelta.setType(type);
    }

    @Override
    public LocalDate getStartDate() {
        return matriculaEnvuelta.getStartDate();
    }

    @Override
    public void setStartDate(LocalDate startDate) {
        matriculaEnvuelta.setStartDate(startDate);
    }

    @Override
    public int getDurationDays() {
        return matriculaEnvuelta.getDurationDays();
    }

    @Override
    public void setDurationDays(int durationDays) {
        matriculaEnvuelta.setDurationDays(durationDays);
    }

    @Override
    public double getCost() {
        return matriculaEnvuelta.getCost();
    }

    @Override
    public void setCost(double cost) {
        matriculaEnvuelta.setCost(cost);
    }

    @Override
    public Payment getPaymentData() {
        return matriculaEnvuelta.getPaymentData();
    }

    @Override
    public void setPaymentData(Payment paymentData) {
        matriculaEnvuelta.setPaymentData(paymentData);
    }

    @Override
    public String getExtras() {
        return matriculaEnvuelta.getExtras();
    }

    @Override
    public void setExtras(String extras) {
        matriculaEnvuelta.setExtras(extras);
    }

    @Override
    public LocalDate calculateEndDate() {
        return matriculaEnvuelta.calculateEndDate();
    }

    @Override
    public boolean isExpired() {
        return matriculaEnvuelta.isExpired();
    }
}
