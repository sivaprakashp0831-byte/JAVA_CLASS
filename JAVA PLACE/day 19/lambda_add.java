import java.util.function.BiFunction;
public class lambda_add {
    public static void main(String[] args) {
        BiFunction<Integer,Integer,Integer> display = (a,b) -> a+b;
        int result = display.apply(10,20);
        System.out.println("Sum: "+result);

    }
}
