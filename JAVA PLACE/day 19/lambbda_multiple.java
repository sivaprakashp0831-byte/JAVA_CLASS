import java.util.*;
import java.util.function.*;
public class lambbda_multiple {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter n1: ");
        int n1 = input.nextInt();
        System.out.print("Enter n2: ");
        int n2= input.nextInt();
        BiFunction<Integer,Integer,Integer> mul = (a,b) -> {
            return a*b;
        };
        int result = mul.apply(n1,n2);
        System.out.println("Multiplication of "+n1+" and "+n2+" is: "+result
        );

    }    
}
