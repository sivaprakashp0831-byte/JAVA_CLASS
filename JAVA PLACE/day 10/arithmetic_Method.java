import java.util.Scanner;

public class arithmetic_Method {
    static double sum(double n1, double n2) {
        return n1 + n2;
    }

    static double sub(double n1, double n2) {
        return n1 - n2;
    }

    static double mul(double n1, double n2) {
        return n1 * n2;
    }

    static double div(double n1, double n2) {
        return n1 / n2;
    }

    static double mod(double n1, double n2) {
        return n1 % n2;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("enter a number1: ");
        double n1 = input.nextDouble();
        System.out.print("enter a number2: ");
        double n2 = input.nextDouble();
        System.out.println("sum: "+sum(n1, n2));
                
        System.out.println("sub: "+sub(n1, n2));
                
        System.out.println(mul(n1, n2));
                
        System.out.println(div(n1, n2));
                
        System.out.println(mod(n1, n2));
               
    }
}
