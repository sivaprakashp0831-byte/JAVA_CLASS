import java.util.Scanner;
public class loopControlContinue {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("number: ");
        int n = input.nextInt();
        int i;
        System.out.println("odd numbers: ");
        for(i=0;i<=n;i++){
            if(i%2==0){
                continue;
            }
            System.out.println(i);
            i++;
        }
        input.close();
    }
}
