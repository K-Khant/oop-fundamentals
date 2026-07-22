public class TestAggregation {
    public static void main(String[] args) {
        // Address object
        Address home = new Address("123 Main St", "Chiang Mai", "50000");
        
        // Student object
        Student student = new Student("650610001", "Somchai", home);
        
        System.out.println(student.getStudentInfo());
    }
}