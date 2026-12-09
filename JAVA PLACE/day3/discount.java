import java.util.Scanner;
public class discount{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("purchase amount: ");
        int amount = input.nextInt();
        int finalAmount;
        int discount;
        int discountAmount;
        if(amount>=5000){
            System.out.print("membership type(primium/regular): ");
            String membership = input.next();
            if("primium".equals(membership)||"PRIMIUM".equals(membership)){
                discount=20;
                System.out.println("you got 20% discount");
                discountAmount=(discount*amount)/100;
                finalAmount=amount-discountAmount;
                System.out.println("your total amount is "+finalAmount);
            }
            else if("regular".equals(membership)||"REGULAR".equals(membership)){
                discount=10;
                System.out.println("you got 10% discount");
                discountAmount=(discount*amount)/100;
                finalAmount=amount-discountAmount;
                System.out.println("your total amount is "+finalAmount);
            }
            else{
                 System.out.println("invalid input");
            }
        }
        else if(amount>=2000 && amount<5000){
            discount=5;
            System.out.println("you got 5% discount");
            discountAmount=(discount*amount)/100;
            finalAmount=amount-discountAmount;
            System.out.println("your total amount is "+finalAmount);
        }
        else {
            discount=0;
            discountAmount=(discount*amount)/100;
            finalAmount=amount-discountAmount;
            System.out.println("you got no discount, your total amount is "+finalAmount);
        }
        input.close();
    }
}