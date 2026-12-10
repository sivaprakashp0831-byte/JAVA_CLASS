import java.util.Scanner;
public class doSumOfN {
     public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int sum=0;
        System.out.print("number: ");
        int n = input.nextInt();
        int i=0;
        do{
            sum=sum+i;
            i++;
        }while(i<=n);
        System.out.println("sum: "+sum);
        input.close();
    }
}
