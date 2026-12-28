import java.util.Scanner;

public class method_divide {
    static void checkValid(int n1,int n2) throws ArithmeticException{
        if(n2==0){
            throw new ArithmeticException("Error: Cannot be divide by zero");              //it not print , it only throw , if catch call it . it will be printed
        }
        System.out.println("Divide: "+n1/n2);
    }
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number1: ");
        int n1 = input.nextInt();
        System.out.print("Enter number2: ");
        int n2 = input.nextInt();
        try{
            checkValid(n1,n2);
        }
        catch(ArithmeticException e){
            System.out.println(e.getMessage());     //print 'Error: Cannot be divide by zero' which is thrown from checkAge method
        }
        input.close();
    }
}
