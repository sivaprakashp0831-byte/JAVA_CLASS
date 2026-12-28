import java.util.*;
public class passwordException{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the password: ");
        String password=input.nextLine();
        if(password.length()<8){
            input.close();
            throw new IllegalArgumentException("Password must contains more than 8 characters");
        }
        System.out.println("password accepted.");
        input.close();
    }
} 