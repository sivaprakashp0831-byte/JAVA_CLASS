import java.util.*;
public class fibonacciRecursion {
    
    // Recursive method to calculate the nth Fibonacci number
    static int fib(int n) {
        // Base cases: 0 and 1
        if (n <= 1) {
            return n;
        }
        // Recursive call
        return fib(n - 1) + fib(n - 2);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int count = input.nextInt(); // Number of terms to print

        System.out.print("Fibonacci Series: ");
        for (int i = 0; i < count; i++) {
            System.out.print(fib(i) + " ");
        }
    }
}