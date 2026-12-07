package LOGIC.FactoryMethod.Day;

import DATA.Membership;
import LOGIC.Builder.MembershipBuilder;
import LOGIC.FactoryMethod.memberShipFactory;

public class memberShipDay implements memberShipFactory {

    @Override
    public Membership newMemberShipType() {
        return new MembershipBuilder()
                .type("Visitante")
                .durationDays(1)
                .cost(20.0)
                .build();
    }
}
