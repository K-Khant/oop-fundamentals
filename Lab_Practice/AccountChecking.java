public class AccountChecking extends Account {

    public AccountChecking(int accNumber, double balance){
        super(accNumber, balance);
    }

    @Override
    public void withdraw(double amount){
        if(amount < getBalance()){
            super.withdraw(amount);
        } else {
            System.out.println("Overdraft limit exceeded. Cannot withdraw.");
        }
    }
}
