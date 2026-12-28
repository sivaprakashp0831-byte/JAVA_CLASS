import java.util.*;
public class Bank {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter balance: ");
        int bal = input.nextInt();
        System.out.print("Enter withdrawal amount: ");
        int withdraw = input.nextInt();
        try{
            if(withdraw> bal ||  withdraw<=0){
                input.close();
                throw new IllegalArgumentException("Invalid");
                
            }
            System.out.println("Remaining balance: "+(bal - withdraw));
        }
        catch(IllegalArgumentException a){
            System.out.println(a.getMessage());
        }
        System.out.println("Thank you!");
        input.close();
    }
}
