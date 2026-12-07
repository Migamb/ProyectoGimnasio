package LOGIC.FactoryMethod.Montly;

import DATA.Membership;
import LOGIC.Builder.MembershipBuilder;
import LOGIC.FactoryMethod.memberShipFactory;

public class memberShipMontly implements memberShipFactory {

    @Override
    public Membership newMemberShipType() {
        return new MembershipBuilder()
                .type("Mensual")
                .durationDays(30)
                .cost(150.0)
                .build();
    }
}
