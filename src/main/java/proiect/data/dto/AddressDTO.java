package proiect.data.dto;

public class AddressDTO {
    private int id;
    private String streetNumber;
    private String zipCode;
    private String city;
    private String country;

    public AddressDTO(String streetNumber, String zipCode, String city, String country) {
        this.streetNumber = streetNumber;
        this.zipCode = zipCode;
        this.city = city;
        this.country = country;
    }

    public AddressDTO(int id, String streetNumber, String zipCode, String city, String country) {
        this(streetNumber, zipCode, city, country);
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public String getStreetNumber() {
        return streetNumber;
    }

    public String getZipCode() {
        return zipCode;
    }

    public String getCity() {
        return city;
    }

    public String getCountry() {
        return country;
    }
}
