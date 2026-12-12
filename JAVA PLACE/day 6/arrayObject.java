import java.util.Arrays;

public class arrayObject {
    public static void main(String[] args) {
        int[] number;      //declare
        number = new int[5];   //initailize
        number[0]=1;
        number[1]=2;
        number[2]=3;
        System.out.println(Arrays.toString(number)); // print whole array
        double num[] = new double[2];       //both declare and initialize
        System.out.println(Arrays.toString(num));
    }
}
