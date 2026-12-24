
import java.util.Scanner;

class Payment {
    double amount;

    Payment(double amount) {
        this.amount = amount;
    }

    void processPayment() {
        System.out.println("Processing Payment");
    }
}

class UPIPayment extends Payment {

    UPIPayment(double amount) {
        super(amount);
    }

    @Override
    void processPayment() {
        System.out.println("UPI Payment");
        System.out.println("Amount: " + amount);
        System.out.println("Payment completed using UPI");
    }
}

class CreditCardPayment extends Payment {

    CreditCardPayment(double amount) {
        super(amount);
    }

    @Override
    void processPayment() {
        System.out.println("Credit Card Payment");
        System.out.println("Amount: " + amount);
        System.out.println("Payment completed using Credit Card");
    }
}

class CashPayment extends Payment {

    CashPayment(double amount) {
        super(amount);
    }

    @Override
    void processPayment() {
        System.out.println("Cash Payment");
        System.out.println("Amount: " + amount);
        System.out.println("Payment completed using Cash");
    }
}

public class Mainhw1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter UPI amount: ");
        double upiAmount = sc.nextDouble();

        System.out.print("Enter Credit Card amount: ");
        double cardAmount = sc.nextDouble();

        System.out.print("Enter Cash amount: ");
        double cashAmount = sc.nextDouble();

        Payment payment;

        payment = new UPIPayment(upiAmount);
        payment.processPayment();

        System.out.println();

        payment = new CreditCardPayment(cardAmount);
        payment.processPayment();

        System.out.println();

        payment = new CashPayment(cashAmount);
        payment.processPayment();

        sc.close();
    }
}
