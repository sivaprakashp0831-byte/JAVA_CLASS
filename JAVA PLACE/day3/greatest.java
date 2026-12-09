import java.util.Scanner;
public class greatest {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("num1: ");
        int num1 = input.nextInt();
        System.out.print("num2: ");
        int num2 = input.nextInt();
        if (num1>num2){
            System.out.println("num1 is gretest");
        }
        else if(num2>num1){
            System.out.println("num2 is greatest");
        }
        else{
            System.out.println("both are equal");
        }
        input.close();
    }
}
