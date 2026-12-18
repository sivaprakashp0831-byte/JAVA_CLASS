import java.util.*;
public class oddEvenMethod {
    static void check(int number){
        if(number%2==0){
            System.out.println("Even");
        }
        else{
            System.out.println("Odd");
        }
    }
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int number;
        System.out.print("enter a number: ");
        number=input.nextInt();
        check(number);

    }
}
