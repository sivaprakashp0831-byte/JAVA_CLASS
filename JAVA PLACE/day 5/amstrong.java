import java.lang.Math;
import java.util.Scanner;
public class amstrong {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = input.nextInt();
        int len = String.valueOf(n).length();
        int dig;
        int sum = 0;
        int temp=n;
        while(temp>=1){
            dig=temp%10;
            sum=sum+ Math.powExact(dig,len);
            temp=temp/10;
        }
        if(sum==n){
            System.out.println("it is amstrong number");
        }
        else{
            System.out.println("it is not amstrong");
    }
    input.close();
    }
   
}
