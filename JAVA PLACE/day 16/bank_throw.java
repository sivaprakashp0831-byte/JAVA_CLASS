import java.util.*;
public class bank_throw {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter balance: ");
        int bal = input.nextInt();
        System.out.print("Enter withdrawal amount: ");
        int withdraw = input.nextInt();
        if(withdraw<=0){
            input.close();
            throw new IllegalArgumentException("Invalid withdraw amount");      //throw error with printing given
        }
        if(withdraw> bal){
            input.close();
            throw new IllegalArgumentException("Insuffient balance");          //throw error with printing given
        }
        System.out.println("Remaining balance: "+(bal - withdraw));
        System.out.println("Thank you!");
        input.close();
    }
}
