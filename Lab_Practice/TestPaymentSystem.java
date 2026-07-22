abstract class Account {

    String name;

    public Account(String name) {
        this.name = name;
    }

    abstract void displayAccount();
}

interface Payment {
    void pay(double amount) throws Exception;
}

class CreditCardAccount extends Account implements Payment {

    public CreditCardAccount(String name) {
        super(name);
    }

    public void displayAccount() {
        System.out.println("Credit Card Account Holder: " + name);
    }

    public void pay(double amount) throws Exception {

        if(amount < 0) {
            throw new Exception("Invalid payment amount");
        }

        System.out.println("Payment made using Credit Card: " + amount);
    }
}

class PayPalAccount extends Account implements Payment {

    public PayPalAccount(String name) {
        super(name);
    }

    public void displayAccount() {
        System.out.println("PayPal Account Holder: " + name);
    }

    public void pay(double amount) throws Exception {

        if(amount < 0) {
            throw new Exception("Invalid payment amount");
        }

        System.out.println("Payment made using PayPal: " + amount);
    }
}

public class TestPaymentSystem {

    public static void main(String[] args) {

        Account a1 = new CreditCardAccount("Alice");
        Account a2 = new PayPalAccount("Bob");

        Payment p1 = (Payment) a1;
        Payment p2 = (Payment) a2;

        try {

            a1.displayAccount();
            p1.pay(200);

            System.out.println();

            a2.displayAccount();
            p2.pay(-50);

        } catch(Exception e) {

            System.out.println("Exception: " + e.getMessage());
        }
    }
}