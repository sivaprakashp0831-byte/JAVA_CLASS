import java.util.Scanner;
class InvalidBalException extends Exception {
    InvalidBalException(String message) {
        super(message);
    }
}

public class balanceExcept {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter a balance: ");
        int bal = sc.nextInt();
        
        System.out.print("Enter withdrawal amt: ");
        int amt = sc.nextInt();
        
        try {
            if (amt > bal || amt <= 0) {
                throw new InvalidBalException("Invalid withdrawal amt.");
            }
            System.out.println("Remaining balance: " + (bal - amt));
        } catch (InvalidBalException e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("Thank you!");
            sc.close();
        }
    }
}