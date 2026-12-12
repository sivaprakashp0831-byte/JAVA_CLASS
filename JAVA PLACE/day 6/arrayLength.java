import java.util.*;
public class arrayLength {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int number[]={1,2,3,4,5};                 //arrays pre assigned values
        for(int i=0;i<number.length;i++){        //arrayname.lenght is used to find length of array
            System.out.println(number[i]);
        }
        int a;
        System.out.print("enter a array length: ");  //length given by user
        int n=input.nextInt();
        int num[] = new int[n];  
        System.out.println("Enter "+n+" numbers");                     //user's length array created
        for(int i=0;i<num.length;i++){                 // getting each element from user
            System.out.print("enter a element: ");
            a=input.nextInt();                          //num[i] = input.nextInt;
            num[i]=a;                                  //add element to array
        }
        for(int j=0;j<num.length;j++){
            System.out.println(num[j]);                 //print each value
        }
        System.out.println("whole array: "+Arrays.toString(num));
        input.close();


    }
}
