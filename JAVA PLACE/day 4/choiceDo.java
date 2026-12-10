import java.util.Scanner;
public class choiceDo {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int n;
        do{
            System.out.print("choice: ");
            n = input.nextInt();
            System.out.println("--menu--");
            System.out.println("1. profile");
            System.out.println("2. home");
            System.out.println("3. setting");
            System.out.println("4. exit");
        }while(n!=0 && n<=4);
        System.out.print("Program exited00");
        input.close();
    }
}
