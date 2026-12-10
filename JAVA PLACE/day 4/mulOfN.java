import java.util.Scanner;
public class mulOfN {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("times: ");
        int times = input.nextInt();
        System.out.print("number: ");
        int number = input.nextInt();
        int i=1;
        while(i<=times){
            System.out.println(i+" X "+number+" = "+number*i);
            i++;
        }
        input.close();
    }
}
