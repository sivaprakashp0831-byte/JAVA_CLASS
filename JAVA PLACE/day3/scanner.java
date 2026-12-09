import java.util.Scanner;
public class scanner{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.err.print("name: ");
        String name = input.nextLine();  // user input for string
        System.err.print("age: ");
        int age = input.nextInt();     //user input for int
        System.err.print("mark: ");
        double mark = input.nextDouble();    //user input for double
        System.err.print("pass(true/false): ");
        boolean pass = input.nextBoolean();    //user input for boolean
        System.out.println("name: "+name);
        System.out.println("age: "+age);
        System.out.println("mark: "+mark);
        System.out.println("pass: "+pass);
        input.close();   //scanner close
    }
}