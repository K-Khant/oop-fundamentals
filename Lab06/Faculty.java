
public class Faculty extends Employee {

    private String officeHours;
    private String rank;

    // Constructor
    public Faculty(String name, String address, String phoneNumber,
            String email, String office, double salary,
            String officeHours, String rank) {
        super(name, address, phoneNumber, email, office, salary);
        this.officeHours = officeHours;
        this.rank = rank;
    }

    // Getters and Setters
    public String getOfficeHours() {
        return officeHours;
    }

    public void setOfficeHours(String officeHours) {
        this.officeHours = officeHours;
    }

    public String getRank() {
        return rank;
    }

    public void setRank(String rank) {
        this.rank = rank;
    }

    @Override
    public String toString() {
        return this.getClass().getSimpleName() + ": " + getName();
    }
}
