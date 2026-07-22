public class AccountSaving extends Account {
    private final int limit = 5;
    private int count;

    public AccountSaving(int accNumber, double balance){
        super(accNumber, balance);
    }

    @Override
    public void withdraw(double amount){
        count++;
        if(count<=limit){
            super.withdraw(amount);
            System.out.println("Withdrawal successful. Remaining balance: "+getBalance());
        } else {
            System.out.println("Your withdrawal limit exceed for this month.");
        }
    }
}
