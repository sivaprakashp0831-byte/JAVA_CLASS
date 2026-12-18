import java.util.*;
public class factRecursion {
    static int fact(int n){
        if(n==0 || n==1){
            return 1;
        }
        else{
            return n*fact(n-1);
        }
        
    }
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("enter a number: ");
        int n = input.nextInt();
        System.out.println("factorial: "+fact(n));
    }
}
