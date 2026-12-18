import java.util.*;

public class inputInstant {
    String name;
    int age;

    static void displaycollege() {
        System.out.println("DRNGP");
    }

    // Removed parameters so it uses the instance variables directly
    void displayName() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        inputInstant s1 = new inputInstant();
        System.out.print("std1 name and age: ");
        s1.name = input.nextLine();
        s1.age = input.nextInt();
        
        input.nextLine(); // Consumes the leftover newline character

        s1.displayName();
        inputInstant.displaycollege();

        inputInstant s2 = new inputInstant();
        System.out.print("std2 name and age: ");
        s2.name = input.nextLine();
        s2.age = input.nextInt();
        
        s2.displayName();
        inputInstant.displaycollege();
        
        input.close();
    }
}
