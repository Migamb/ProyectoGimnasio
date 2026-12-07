package LOGIC.Decorator;

import DATA.Membership;

public class CasilleroDecorator extends MembershipDecorator {

    private static final double COSTO_CASILLERO = 20.0;

    public CasilleroDecorator(Membership matriculaEnvuelta) {
        super(matriculaEnvuelta);
    }

    @Override
    public double getCost() {
        return matriculaEnvuelta.getCost() + COSTO_CASILLERO;
    }

    @Override
    public String getExtras() {
        return "Casillero";
    }
}
