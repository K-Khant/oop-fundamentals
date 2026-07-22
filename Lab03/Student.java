public class Student {
    // Private
    private String studentID;
    private String name;
    private Address address;  // Aggregation
    
    // Constructor
    public Student(String studentID, String name, Address address) {
        this.studentID = studentID;
        this.name = name;
        this.address = address;
    }
    
    // Method
    public String getStudentInfo() {
        return "Student ID: " + studentID + "\n" +
               "Name: " + name + "\n" +
               "Address: " + address.getStreet() + ", " + 
                            address.getCity() + ", " + 
                            address.getZipCode();
    }
}