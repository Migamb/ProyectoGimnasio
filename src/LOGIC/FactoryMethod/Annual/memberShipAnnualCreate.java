package LOGIC.FactoryMethod.Annual;

import LOGIC.FactoryMethod.*;

public class memberShipAnnualCreate extends createMemberShip {

    @Override
    protected memberShipFactory createMemberShipConcrete() {
        return new memberShipAnnual();
    }
}
