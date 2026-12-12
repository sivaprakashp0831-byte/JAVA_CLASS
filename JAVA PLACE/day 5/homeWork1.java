import java.util.Scanner;
public class homeWork1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("enter number1: ");
        int a= input.nextInt();
        System.out.print("enter number2: ");
        int b= input.nextInt();
        while(b!=0){
            int temp=b;
            b = a%b;
            a=temp;
        }
        System.out.println("GCD: "+a);
        input.close();

    }
}
