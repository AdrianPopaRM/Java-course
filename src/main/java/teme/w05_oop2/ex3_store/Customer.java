package teme.w05_oop2.ex3_store;


public class Customer {
    private Address address;
    private String firstName;
    private String lastName;
    private String cnp;

    public Customer(String firstName, String lastName, String cnp, Address address) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.cnp = cnp;
        this.address = new Address(address.getStreet(),
                address.getStreetNumber(),
                address.getTown());
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getCnp() {
        return cnp;
    }

    @Override
    public String toString() {
        return "Customer{firstName= " + firstName + '\'' +
                ", lastName= " + lastName + '\'' +
                ", cnp= " + cnp + '\'' +
                address.toString() + '}';
    }
}
