import java.util.*;
public class stringArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("enter size: ");
        int n = input.nextInt();
        String[] name = new String[n];
        String a ;
        for(int i=0;i<name.length;i++){
            System.out.print("enter name: ");
            a=input.next();
            name[i]=a;
        }
        for(int i=0;i<name.length;i++){
            System.out.println(name[i]);
        }
        System.out.println("Whole array: "+Arrays.toString(name));
        input.close();

    }
}
