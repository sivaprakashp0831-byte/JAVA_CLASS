public class Bank_details {
    String name;
    long acc_no;
    int balance;
    
    void details(){
        System.out.println("Name: "+name);
        System.out.println("Account no: "+acc_no);
        System.out.println("Balance: "+balance);
    }
    public static void main(String[] args) {
        Bank_details s1 = new Bank_details();
        s1.name="Kumar";
        s1.acc_no =64782946829L;
        s1.balance = 45000;
        s1.details();

        Bank_details s2 = new Bank_details();
        s2.name="Ramesh";
        s2.acc_no = 769047493498L;
        s2.balance = 1779;
        s2.details();


    }
}


