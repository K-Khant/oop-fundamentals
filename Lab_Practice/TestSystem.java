
public class TestSystem {

    public static void main(String[] args) {
        Account a1 = new CreditCardAccount("Win");
        Payment p1 = (Payment)a1;
        try {
            a1.displayAccount();
            p1.pay(-100);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

}

interface Payment {

    void pay(double amount) throws Exception;
}

abstract class Account {

    String name;

    public Account(String name) {
        this.name = name;
    }

    abstract void displayAccount();
}

class CreditCardAccount extends Account implements Payment {

    public CreditCardAccount(String name) {
        super(name);
    }

    public void displayAccount() {
        System.out.println(name);
    }

    public void pay(double amount) throws Exception{
        if (amount < 0) {
            throw new Exception("Invalid");
        }
        System.out.println("Payment succeed");
    }
}
