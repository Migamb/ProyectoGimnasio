package DATA;

public class Customer {

    private String name;
    private String lastName;
    private String DNI;
    private String phoneNumber;
    private Membership membership;

    public Customer() {
    }

    public Customer(String name, String lastName, String DNI, String phoneNumber, Membership membership) {
        this.name = name;
        this.lastName = lastName;
        this.DNI = DNI;
        this.phoneNumber = phoneNumber;
        this.membership = membership;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getDNI() {
        return DNI;
    }

    public void setDNI(String DNI) {
        this.DNI = DNI;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public Membership getMembership() {
        return membership;
    }

    public void setMembership(Membership membership) {
        this.membership = membership;
    }
}
