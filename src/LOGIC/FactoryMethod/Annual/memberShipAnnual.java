package LOGIC.FactoryMethod.Annual;

import DATA.Membership;
import LOGIC.Builder.MembershipBuilder;
import LOGIC.FactoryMethod.memberShipFactory;

public class memberShipAnnual implements memberShipFactory {

    @Override
    public Membership newMemberShipType() {
        return new MembershipBuilder()
                .type("Anual")
                .durationDays(365)
                .cost(1200.0)
                .build();
    }
}
