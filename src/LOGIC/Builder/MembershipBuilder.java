package LOGIC.Builder;

import DATA.Membership;
import java.time.LocalDate;


public class MembershipBuilder {

    private String type;
    private int durationDays;
    private double cost;
    private LocalDate startDate;

    public MembershipBuilder type(String type) {
        this.type = type;
        return this;
    }

    public MembershipBuilder durationDays(int durationDays) {
        this.durationDays = durationDays;
        return this;
    }

    public MembershipBuilder cost(double cost) {
        this.cost = cost;
        return this;
    }

    public MembershipBuilder startDate(LocalDate startDate) {
        this.startDate = startDate;
        return this;
    }

    public Membership build() {
        

        Membership m = new Membership();
        m.setType(type);
        m.setDurationDays(durationDays);
        m.setCost(cost);
        m.setStartDate(startDate != null ? startDate : LocalDate.now());
        return m;
    }
}
