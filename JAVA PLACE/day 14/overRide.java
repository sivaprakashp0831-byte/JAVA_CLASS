class payment{
    void pay(String mode,double amount){
        System.out.println("Paying: "+amount+" via: "+mode);
    }
}
class upiPayment extends payment{
    @Override
    void pay(String mode,double amount){
        super.pay(mode,amount);
        System.out.println("Zero-fee UPI "+ amount);
    }
}
public class overRide {
    public static void main(String[] args) {
        payment p = new upiPayment();                     //Dynamic dispatch
        p.pay("G-Pay", 5000);
    }
}
