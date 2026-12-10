import java.util.Scanner;
public class loopControlBreak {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int i=0;
        System.out.print("enter number: ");
        int n = input.nextInt();
        System.out.print("enter stop: ");
        int s = input.nextInt();
        while(i<=n){
            if(i==s){
                break;
            }
            System.out.println(i);
            i++;
        }
        if(s>=n){
            System.out.println("max is number");
        }
        System.out.println("End.");
    }
}
