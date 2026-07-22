
public class AddressTest {
    public static void main(String[] args) {
        Address address = new Address("aya", "madalay", "00000");
        AddressStudent stu = new AddressStudent("11111", "win", address);

        System.out.println(stu.getDetail());
    }
}
