import java.util.Scanner;
public class largestOf3 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("n1: ");
        int n1 = input.nextInt();
        System.out.print("n2: ");
        int n2 = input.nextInt();
        System.out.print("n3: ");
        int n3 = input.nextInt();
        int largest;
        if(n1>n2){
            if(n1>n3){
                largest=n1;
                System.out.println(largest+" n1 is greatest.");
            }
        }
        else if(n2>n1){          //also using else if/if
            if(n2>n3){
                largest=n2;
                System.out.println(largest+" n2 is greatest.");
            }
        }
        if(n3>n1){         //also using else if/if
            if(n3>n2){
                largest=n3;
                System.out.println(largest+" n3 is greatest.");
            }
        }
        else{
            System.out.println("numbers may equal or invalid.");
        }
        input.close();
    }
}
