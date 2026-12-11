import java.lang.Math;
import java.util.Scanner;
public class amstrongCount {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = input.nextInt();
        int count=0;
        int dig;
        int temp=n;
        int sum = 0;
        while(temp>0){
            temp=temp/10;
            count=count+1;
        }
        temp=n;
        while(temp>0){
            dig=temp%10;
            sum=sum+(int)Math.pow(dig,count);
            temp=temp/10;
        }
        if (n==sum){
            System.out.println(n+" is amstrong number.");
        }
        else{
            System.out.println(n+" is not amstrong number.");
        }
        input.close();
    }
}
