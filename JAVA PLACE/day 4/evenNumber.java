import java.util.Scanner;
public class evenNumber {
    public static void main(String[] agrs) {
        Scanner input = new Scanner(System.in);
        int i = 0;
        System.out.print("number: ");
        int n = input.nextInt();
        while(i<=n){
            if (i%2==0){
                System.out.println(i);
            }
            i++;
        }
        input.close();
    }
}
