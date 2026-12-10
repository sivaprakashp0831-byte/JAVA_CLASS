import java.util.Scanner;
public class doPassword {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int password=5555;
        int n;
        System.out.println("enter your password(type:0000 to 'exit')");
        do{
            System.out.print("password: ");
            n = input.nextInt();
            if(n==password){
                System.out.println("correct password");
                break;
            }
            else if(n==0000){
                System.out.println("exited.");
                break;
            }else{
                System.out.println("wrong password. try again");
            }
            
        }while(true);
        input.close();
    }
}
