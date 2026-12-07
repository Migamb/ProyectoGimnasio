package LOGIC.FactoryMethod;

import DATA.Membership;
import LOGIC.FactoryMethod.Annual.memberShipAnnualCreate;
import LOGIC.FactoryMethod.Day.memberShipDayCreate;
import LOGIC.FactoryMethod.Montly.membershipMontlyCreate;
import LOGIC.FactoryMethod.Quarterly.memberShipQuarterlyCreate;

public abstract class createMemberShip {

    protected abstract memberShipFactory createMemberShipConcrete();

    public Membership createNewMemberShip() {
        memberShipFactory factory = createMemberShipConcrete();
        return factory.newMemberShipType();
    }

    public static Membership fromType(String type) {
        createMemberShip creator;
        switch (type) {
            case "Anual":       creator = new memberShipAnnualCreate();    break;
            case "Trimestral": creator = new memberShipQuarterlyCreate(); break;
            case "Visitante":  creator = new memberShipDayCreate();       break;
            default:    creator = new membershipMontlyCreate();    break; 
        }
        return creator.createNewMemberShip();
    }
}
