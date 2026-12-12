import java.lang.Math;
import java.util.Scanner;
public class homeWork2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("enter number1: ");
        int a= input.nextInt();
        System.out.print("enter number2: ");
        int b= input.nextInt();
        int x=a;
        int y=b;
        while(y!=0){
            int temp=y;
            y = x%y;
            x=temp;
        }
        int gcd=Math.abs(x);
        System.out.println("LCM: "+(a*b)/gcd);
        input.close();

    }
}
