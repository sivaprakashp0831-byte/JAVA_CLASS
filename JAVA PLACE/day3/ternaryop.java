import java.util.Scanner;
public class ternaryop {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("num: ");
        int num = input.nextInt();
        String check = (num%2==0)?"even":"odd";
        System.out.println(num+" "+check);
        input.close();
    }
}
