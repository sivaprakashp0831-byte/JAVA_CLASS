import java.util.Scanner;
import java.util.function.Function;
public class lambdaCube {
    public static void main(String[] args) {
        Function<Integer,Integer> calc=num->{
            int sq=num*num*num;
            return sq;
        };
        System.out.print("enter number: ");
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int res1=calc.apply(a);
        System.out.println(res1);
    }
}
