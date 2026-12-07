package LOGIC.FactoryMethod.Quarterly;
import LOGIC.FactoryMethod.*;

public class memberShipQuarterlyCreate extends createMemberShip{
    @Override
    protected memberShipFactory createMemberShipConcrete() {
        return new memberShipQuarterly();
    }
}
