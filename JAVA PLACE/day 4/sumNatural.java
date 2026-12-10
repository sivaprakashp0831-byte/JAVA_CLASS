import java.util.Scanner;
public class sumNatural {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int sum=0;
        System.out.print("number: ");
        int n = input.nextInt();
        int i=0;
        while(i<=n){
            sum=sum+i;
            i++;
        }
        System.out.println("sum: "+sum);
        input.close();
    }
}
