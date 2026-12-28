import java.util.*;
public class throw_exception {
    public static void main (String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter age: ");
        int age = input.nextInt();
        try{
            if(age<18){
                throw new ArithmeticException("Not eligible to vote");       //created by programmer
            }
            System.out.println("Eligible to vote");
        }
        catch( ArithmeticException a){
            System.out.println(a.getMessage());         //call throw that we created with variable
        }
        System.out.println("program completed");
    }
}
