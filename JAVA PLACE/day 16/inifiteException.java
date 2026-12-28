import java.util.*;
public class inifiteException {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int a = input.nextInt();
        int b = input.nextInt();
        try {
            int c=a/b;
            System.out.println("Division: "+c);

        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by 'Zero' ");
        }
        input.close();
    }
}
