package LOGIC.FactoryMethod.Montly;

import LOGIC.FactoryMethod.*;

public class membershipMontlyCreate extends createMemberShip {
    @Override
    protected memberShipFactory createMemberShipConcrete() {
        return new memberShipMontly();
    }
}
