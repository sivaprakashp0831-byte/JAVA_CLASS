import java.util.Scanner;
public class student_details {
    String name;          //one default input
    int age;
    student_details(){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter your Name: ");
        name=input.nextLine();
        System.out.print("Enter your Age: ");
        age=input.nextInt();
    }
    void display(){
        System.out.println("--------------------------");
        System.out.println("Student Name: "+name);
        System.out.println("Student Age: "+age);
        System.out.println("--------------------------");
    }
    void show(student_details s){
        s.display();
    }
    void callDisplay(){
        //passing current object
        show(this);
    }
    public static void main(String[] args) {
        student_details s1 = new student_details();
        s1.callDisplay();
        student_details s2 = new student_details();
        s2.callDisplay();

    }
}
