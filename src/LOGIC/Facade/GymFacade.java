package LOGIC.Facade;

import DATA.Customer;
import DATA.CustomerDAO;
import DATA.Membership;
import LOGIC.FactoryMethod.createMemberShip;

public class GymFacade {

    private final CustomerDAO customerDAO;

    public GymFacade() {
        this.customerDAO = new CustomerDAO();
    }

    public Membership crearMatricula(String tipo) {
        return createMemberShip.fromType(tipo);
    }

    public boolean guardarMatricula(String dni, Membership matricula) {
        return customerDAO.saveMembership(dni, matricula);
    }

    public Customer buscarCliente(String dni) {
        return customerDAO.getCustomerByDNI(dni);
    }
}