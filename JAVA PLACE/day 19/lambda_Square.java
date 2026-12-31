import java.util.*;
import java.util.function.Function;
public class lambda_Square {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Function<Integer,Integer> square = num -> {
            num=num*num;
            return num;
        };
        System.out.print("Enter a number: ");
        int n = input.nextInt();
        int res = square.apply(n);
        System.out.println("Square of "+n+" is : "+res);
    }    
}
