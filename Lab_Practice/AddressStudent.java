public class AddressStudent {
    private String id;
    private String name;
    private Address address;

    public AddressStudent(String id, String name, Address address){
        this.id = id;
        this.name = name;
        this.address = address;
    }

    public String getDetail(){
        return "ID: "+id+"Name: "+ name + ", Street: "+address.getStreet()+", City: "+address.getCity()+", Zipcode: "+ address.getZip();
    }
}
