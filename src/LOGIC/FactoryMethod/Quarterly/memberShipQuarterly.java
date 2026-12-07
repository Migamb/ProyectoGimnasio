package LOGIC.FactoryMethod.Quarterly;

import DATA.Membership;
import LOGIC.Builder.MembershipBuilder;
import LOGIC.FactoryMethod.memberShipFactory;

public class memberShipQuarterly implements memberShipFactory {

    @Override
    public Membership newMemberShipType() {
        return new MembershipBuilder()
                .type("Trimestral")
                .durationDays(90)
                .cost(400.0)
                .build();
    }
}
