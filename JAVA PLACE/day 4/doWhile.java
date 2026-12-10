import java.util.*;
public class doWhile {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int i = 1;
        System.out.print("n: ");
        int n = input.nextInt();
        do{
            System.out.println(i);
            i++;
        }while(i<=n);
        input.close();
    }
}
