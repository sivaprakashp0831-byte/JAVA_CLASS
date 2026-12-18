import java.util.Scanner;
public class homeWorks{
    static void digits(int n){
        if(n<=0){
        return count;
        }
        int dig;
        int count=0;
        int sum=0;
        dig=n%10;
        System.out.print(dig+" ");
        count++;
        sum=sum+dig;
        n=n/10;
        digits(n);
    }
    public static void main(String args[]){
        Scanner input =new Scanner(System.in);
        int n=input.nextInt();
        
        digits(n);
        System.out.println("count: "+count);
        System.out.println("sum: "+sum);
        input.close();
    }
}

