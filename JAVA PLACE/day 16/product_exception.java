import java.util.Scanner;
public class product_exception {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Quantity: ");
        int quantity=input.nextInt();
        if(quantity<=0){
            input.close();
            throw new IllegalArgumentException("Quantity must be Greater than zero");
        }
        int cost = quantity*100;
        System.out.println("Total Cost:"+cost);
        input.close();
    }
}
