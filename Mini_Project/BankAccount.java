
class BankAccount {

    // Private variables - Encapsulation
    private String customerName;
    private int accountNumber;
    private double balance;

    // Default access variable
    String bankName = "ABC Bank";

    // Protected variable
    protected String branch = "Chennai";

    // Static variable - common for all objects
    static String bankType = "Indian Bank";

    // Instance variable - belongs to each object
    String accountType;

    // Constructor
    BankAccount(String customerName, int accountNumber,
                double balance, String accountType) {

        this.customerName = customerName;
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.accountType = accountType;
    }

    // Setter methods
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        }
    }

    // Getter methods
    public String getCustomerName() {
        return customerName;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    // Deposit method
    public void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Amount deposited: " + amount);
        }
    }

    // Withdraw method
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance = balance - amount;
            System.out.println("Amount withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance!");
        }
    }

    // Display customer and account details
    public void displayDetails() {
        System.out.println("\n--- ACCOUNT DETAILS ---");
        System.out.println("Customer Name : " + customerName);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Type  : " + accountType);
        System.out.println("Balance       : " + balance);
        System.out.println("Bank Name     : " + bankName);
        System.out.println("Branch        : " + branch);
        System.out.println("Bank Type     : " + bankType);
    }
}

class BankingApplication {

    public static void main(String[] args) {

        // Creating objects
        BankAccount customer1 =
            new BankAccount("Siva", 1001, 5000, "Savings");

        BankAccount customer2 =
            new BankAccount("Arun", 1002, 8000, "Current");

        // Customer 1 operations
        customer1.displayDetails();

        customer1.deposit(2000);
        customer1.withdraw(1000);

        System.out.println("Final Balance: " +
                           customer1.getBalance());

        // Customer 2 operations
        customer2.displayDetails();

        customer2.deposit(3000);

        // Using setter
        customer2.setCustomerName("Arun Kumar");    // Modify private variable

        System.out.println("Updated Name: " +
                           customer2.getCustomerName());

        System.out.println("Final Balance: " +
                           customer2.getBalance());
    }
}
