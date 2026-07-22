public class SavingAccount extends Account {

    private int withdrawCount;
    private int withdrawLimit;

    public SavingAccount(int accNumber, double balance) {
        super(accNumber, balance);
        this.withdrawCount = 0;
        this.withdrawLimit = 5;
    }

    public SavingAccount(String name) {
        super(name);
        this.withdrawCount = 0;
        this.withdrawLimit = 5;
    }

    @Override
    public double withdraw(double amount) {

        withdrawCount++;

        if (withdrawCount > withdrawLimit) {
            System.out.println("Your withdraw can not process.");
            System.out.println("This month you attempt to withdraw " + withdrawCount + " times.");
            return balance;
        }

        if (amount > balance) {
            System.out.println("Your account has not enough money.");
            withdrawCount--; // Don't count
            return balance;
        }

        super.withdraw(amount);
        System.out.println("Withdrawal Count: " + withdrawCount);
        System.out.println("Your Balance: " + balance);
        return balance;
    }
}