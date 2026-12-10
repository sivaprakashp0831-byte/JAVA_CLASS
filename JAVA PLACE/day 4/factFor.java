import java.util.Scanner;
public class factFor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("number: ");
        int n = input.nextInt();
        int fact=1;
        for(int i=1;i<=n;i++){
            fact=fact*i;
        }
        System.out.print("factorial: "+fact);
        input.close();
    }
}
