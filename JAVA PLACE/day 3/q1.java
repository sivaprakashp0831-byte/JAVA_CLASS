import java.util.Scanner;
public class q1 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("number: ");
        int number = input.nextInt();
        if (number>0){
            System.out.println("positive number");
        }
        else if(number==0){
            System.out.println("zero");
        }
        else{
            System.out.println("negative");
        }
        input.close();

    }
}
