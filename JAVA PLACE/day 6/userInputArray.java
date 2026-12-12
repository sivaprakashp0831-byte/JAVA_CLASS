import java.util.Arrays;
import java.util.Scanner;
public class userInputArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("enter a array length: ");               //length given by user
        int n=input.nextInt();
        int num[] = new int[n];  
        System.out.println("Enter "+n+" numbers");               //user's length array created
        for(int i=0;i<n;i++){                                    // getting each element from user
            System.out.print("enter a element: ");
            num[i]=input.nextInt();                              //num[i] = input.nextInt; add element to array
        }
        for(int j=0;j<n;j++){
            System.out.println(num[j]);                          //print each value
        }
        System.out.println("whole array: "+Arrays.toString(num));
        input.close();


    }
}
