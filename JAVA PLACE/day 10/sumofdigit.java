import java.util.Scanner;
public class sumofdigit {
    static int sum;
    static int  sumofDigit(int n){
        if(n==0){
            return 0;            //because int
        }
        int digit=n%10;
        return digit+sumofDigit(n/10);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the number:");
        int num=sc.nextInt();
        int result=sumofDigit(num);
        System.out.println("The sum of Digit :"+result);
        sc.close();
    }
    
}