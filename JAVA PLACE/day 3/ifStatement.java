import java.util.Scanner;
public class ifStatement {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("name: ");
        String name = input.nextLine();
        System.err.print("age: ");
        int age = input.nextInt();
        if(age>=18){
            System.out.println(name+" is eligible for voting");
        }
        input.close();
    }
}
