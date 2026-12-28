abstract class payment{
    String mode;
    payment(String mode){
        this.mode=mode;
    }
    abstract void displaymode();
}
class upi extends payment{
    upi() {
        super("UPI");
    }
    @Override
    void displaymode(){
        System.out.println("payment mode is: "+mode);
        System.out.println("No discount");

    }
}
class creditCard extends payment{
    creditCard(){
        super("CreditCard");
    }
    @Override
    void displaymode(){
        System.out.println("payment mode is: "+mode);
        System.out.println("2% discount available");

    }

}
class netbanking extends payment{
    netbanking(){
        super("CreditCard");
    }
    @Override
    void displaymode(){
        System.out.println("payment mode is: "+mode);
        System.out.println("3% discount available");

    }

}
public class paymentMethod{
    public static void main(String[] args) {
        payment upi = new upi();
        payment card = new creditCard();
        payment net = new netbanking();
        upi.displaymode();
        card.displaymode();
        net.displaymode();
    }
}
