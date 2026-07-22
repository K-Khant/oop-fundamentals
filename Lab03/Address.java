public class Address {
    // Private
    private String street;
    private String city;
    private String zipCode;
    
    // Constructor
    public Address(String street, String city, String zipCode) {
        this.street = street;
        this.city = city;
        this.zipCode = zipCode;
    }
    
    // Getter
    public String getStreet() {
        return street;
    }
    
    public String getCity() {
        return city;
    }
    
    public String getZipCode() {
        return zipCode;
    }
}