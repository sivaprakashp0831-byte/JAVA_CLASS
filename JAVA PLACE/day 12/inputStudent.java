import java.util.*;
public class inputStudent {
    String name;
    int age;
    inputStudent(){
        Scanner input = new Scanner(System.in);
        System.out.print("enter a name: ");
        name=input.nextLine();
        System.out.print("enter a age: ");
        age=input.nextInt();
    }
    void display(){
        System.out.println("name: "+name);
        System.out.println("age :"+age);
    }
    public static void main(String[] args) {
        inputStudent s1 = new inputStudent();
        s1.display();
        inputStudent s2 = new inputStudent();
        s2.display();
        
    }
}
