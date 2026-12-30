import java.util.*;

class Student implements Comparable<Student> {
  int id;
  String name;
  int marks;
  Student(int id, String name, int marks) {
    this.id = id;
    this.name = name;
    this.marks = marks;
    }

        
    public int compareTo(Student s) {
      return this.marks - s.marks; // Sort by marks in ascending order
    }
    
}
public class Main {
    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();
        students.add(new Student(1, "Akil", 85));
        students.add(new Student(2, "Bob", 90));
        students.add(new Student(3, "Charlie", 100));
        students.add(new Student(4, "Priya", 60));

        Collections.sort(students);
        System.out.println("Students sorted by marks");
        for (Student s : students) {
            System.out.println(s.id + " " + s.name + " " + s.marks);
        }
    }
}
