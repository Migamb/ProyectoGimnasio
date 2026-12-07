package LOGIC.FactoryMethod.Day;

import LOGIC.FactoryMethod.*;

public class memberShipDayCreate extends createMemberShip {

    @Override
    protected memberShipFactory createMemberShipConcrete() {
        return new memberShipDay();
    }
}
