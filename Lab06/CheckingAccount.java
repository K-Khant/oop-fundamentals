public class CheckingAccount extends Account {
    
    public CheckingAccount(int accNumber, double balance) {
        super(accNumber, balance);
    }

    public CheckingAccount(String name) {
        super(name);
    }

    @Override
    public double withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Your account has not enough money.");
            return balance;
        }

        super.withdraw(amount);
        return balance;
    }
}