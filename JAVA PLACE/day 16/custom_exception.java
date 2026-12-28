import java.util.*;
class invalidAgeException extends Exception{
    invalidAgeException(String message){
        super(message);
    }
}
public class custom_exception {
    static void checkAge(int age) throws invalidAgeException{
        if(age<18){
            throw new invalidAgeException("Age must be 18 or greater");
        }
    System.out.println("Eligible for vote");
    }
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter age: ");
        int age = input.nextInt();
        try{
            checkAge(age);
        }
        catch(invalidAgeException e){
            System.out.println(e.getMessage());
        }
        System.out.println("program end.");
        input.close();
    }
}
