import java.util.Date;

public class Account {

    //data fields
    protected int accNumber;
    protected double balance;
    protected double annualRate;
    protected Date dateCreated;
    protected String name;

    //constructor
    public Account(int accNumber, double balance) {
        this.accNumber = accNumber;
        this.balance = balance;
        this.annualRate = 10.0;
        this.dateCreated = new Date();
    }

    //constructor with name
    public Account(String name) {
        this.name = name;
        this.accNumber = 0;
        this.balance = 0.0;
        this.annualRate = 10.0;
        this.dateCreated = new Date();
    }

    public double deposit(double amount) {
        balance += amount;
        return balance;
    }

    public double withdraw(double amount) {
        balance -= amount;
        return balance;
    }

    @Override
    public String toString() {
        return "Account Number: " + accNumber + ", Balance: " + balance + ", Annual Rate: " + annualRate;
    }
}