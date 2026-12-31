import java.util.*;
import java.util.function.*;
public class oddEven_lambda {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = input.nextInt();
        Consumer<Integer> check = a ->{
            if(a%2==0){
                System.out.println("Even");
            }else{
                System.out.println("Odd");
            }
        };
        check.accept(n);
        
    }
}
