import java.util.Scanner;

public class doubleCatch {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int numbers[] ={10,20,30};
        System.out.print("enter number1: ");
        int a = input.nextInt();
        System.out.print("enter number2: ");
        int b = input.nextInt();
        try {
            int c=a/b;                                //if it error next statement will not execute
            System.out.println("Division: "+c); 

        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by 'Zero' ");
        }
        System.out.print("enter accessing index for array[0,1,2]: ");
        int i=input.nextInt();
        try {
            System.out.println("value at index "+(i)+" is: "+numbers[i]);
        }catch(ArrayIndexOutOfBoundsException o){
            System.out.println("arrays accessing out of boundary(Invalid index)");
        }
        input.close();
    }
}
