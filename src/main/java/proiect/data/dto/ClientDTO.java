package proiect.data.dto;

public class ClientDTO {
    private int id;
    private String firstName;
    private String lastName;
    private String email;
    private int addressId;

    public ClientDTO(String firstName, String lastName, String email, int addressId) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.addressId = addressId;
    }

    public ClientDTO(int id, String firstName, String lastName, String email, int addressId) {
        this(firstName, lastName, email, addressId);
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public int getAddressId() {
        return addressId;
    }
}
