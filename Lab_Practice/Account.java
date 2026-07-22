
public class Account {

    private int accNumber;
    private  double balance;

    public Account(int accNumber, double balance) {
        this.accNumber = accNumber;
        this.balance = balance;
    }

    public int getAccNumber(){
        return accNumber;
    }
    
    public double getBalance(){
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public void withdraw(double amount) {
        if (balance > amount) {
            balance -= amount;
        } else {
            System.out.println("No enough money.");
        }
    }


}
