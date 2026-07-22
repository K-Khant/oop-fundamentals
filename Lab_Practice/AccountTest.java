public class AccountTest {
    public static void main(String[] args) {
        AccountChecking ck = new AccountChecking(11111, 500.0);
        AccountSaving sk = new AccountSaving(22222, 1000.0);

        System.out.println("Saving Account Balance: "+sk.getBalance());
        // sk.withdraw(100);
        for (int i = 0; i < 6; i++) {
            sk.withdraw(100);
        }
        System.out.println();

        System.out.println("Checking Account Balance: "+ck.getBalance());
        ck.withdraw(200);
        System.out.println("Checking Account Balance: "+ck.getBalance());
        ck.withdraw(700);
    }
}
