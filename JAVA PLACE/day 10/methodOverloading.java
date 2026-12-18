import java.util.Scanner;
public class methodOverloading {
    static int mul(int a, int b){
        return a*b;
    }
    static int mul(int a, int b, int c){
        return a*b*c;
    }
    static double mul(double a1, double b1){
        return a1*b1;
    }
    public static void main(String[] args){
        System.out.println(mul(5,5));
        System.out.println(mul(10,10,10));
        System.out.println(mul(10.0,20.0));
    }
}
