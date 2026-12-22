public class BankAccount {
    //private variable --data hiding
    private double balance;                                //only balance is private(so it can't be accessed outside the class)
    //method to deposite money
    public void deposite (double amount){
        if(amount>0){
            balance = balance + amount;
            System.out.println("Amount Deposited: "+amount);
        }
        else{
            System.out.println("Invalid deposite amount.");
        }
    }
    public void withdraw(double amount){
        if(amount> 0 && amount<=balance){
            balance=balance-amount;
            System.out.println("Amount Withdrawed: "+amount);
        }
        else{
            System.out.println("Insufficient amount");
        }
    //method to display amount
    }public void displayBalance(){
        System.out.println("Current Balance: "+balance);
    }
    public static void main(String[] args) {
        BankAccount account = new BankAccount();
        account.deposite(5000);
        account.withdraw(2000);
        account.displayBalance();
    }

}

