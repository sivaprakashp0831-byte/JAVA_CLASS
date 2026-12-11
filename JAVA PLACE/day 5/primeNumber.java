import java.util.Scanner;
public class primeNumber {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("enter a number: ");
        int n = input.nextInt();
        boolean prime=true;
        if(n<=0){
            System.out.println("it is not prime");
        }
        else{
            for(int i=2;i<=n-1;i++){
                if(n%i==0){
                    prime=false;
                    break;
                }
            }
        }
        if(prime==true){        //if(prime){}
            System.out.println("it is prime");
        }
        else{
            System.out.println("it is not prime");
        }
        input.close();
    
        
    }
}
