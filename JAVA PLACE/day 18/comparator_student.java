import java.util.*;

class student {
    int id;
    String name;
    int mark;

    student(int id, String name, int mark) {
        this.id = id;
        this.name = name;
        this.mark = mark;
    }

    // Added to print student details cleanly
    @Override
    public String toString() {
        return id + " " + name + " " + mark;
    }
}

class NameComparator implements Comparator<student> {
    public int compare(student s1, student s2) {
        return s1.name.compareTo(s2.name);
    }
}

public class comparator_student {
    public static void main(String[] args) {
        ArrayList<student> stu = new ArrayList<>();
        stu.add(new student(1, "saji", 87));
        stu.add(new student(2, "siva", 89));
        stu.add(new student(3, "sasuke", 56));
        stu.add(new student(4, "sharo", 76));
        stu.add(new student(5, "saru", 78));

        // Use Collections (with an 's') and pass the NameComparator object
        Collections.sort(stu, new NameComparator());

        // Print the sorted list
        for (student s : stu) {
            System.out.println(s);
        }
    }
}
