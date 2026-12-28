
import java.util.Scanner;

class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
}

class Student extends Person {
    int rollNumber;
    int mark1, mark2, mark3;

    Student(String name, int age, int rollNumber,
            int mark1, int mark2, int mark3) {

        super(name, age);

        this.rollNumber = rollNumber;
        this.mark1 = mark1;
        this.mark2 = mark2;
        this.mark3 = mark3;
    }

    int calculateTotal() {
        return mark1 + mark2 + mark3;
    }

    double calculateAverage() {
        return calculateTotal() / 3.0;
    }

    String calculateGrade() {

        double average = calculateAverage();

        if (average >= 90) {
            return "A";
        }
        else if (average >= 75) {
            return "B";
        }
        else if (average >= 50) {
            return "C";
        }
        else {
            return "Fail";
        }
    }

    void displayDetails() {

        System.out.println("Student Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Total Marks: " + calculateTotal());
        System.out.printf("Average: %.2f%n", calculateAverage());
        System.out.println("Grade: " + calculateGrade());
    }
}

public class hw1{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();

        System.out.print("Enter Roll Number: ");
        int roll = sc.nextInt();

        System.out.print("Enter Mark 1: ");
        int mark1 = sc.nextInt();

        System.out.print("Enter Mark 2: ");
        int mark2 = sc.nextInt();

        System.out.print("Enter Mark 3: ");
        int mark3 = sc.nextInt();

        Student s = new Student(name, age, roll,
                                mark1, mark2, mark3);

        s.displayDetails();
    }
}
