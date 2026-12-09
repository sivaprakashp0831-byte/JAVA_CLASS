import java.util.Scanner;
public class ifElse {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in) ;
        System.out.print("name: ");
        String name = input.nextLine();
        System.out.print("age: ");
        int age = input.nextInt();
        if (age>=18){
            System.out.println(name+" is eligible for voting.");
        }
        else{
            System.out.println(name+" is not eligible for voting.");
        }
        input.close();
    }
}
