
import java.util.*;

public class HashMapExample {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        HashMap<Integer, String> students = new HashMap<>();

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {

            System.out.print("Enter student ID: ");
            int id = sc.nextInt();

            System.out.print("Enter student name: ");
            String name = sc.next();

            students.put(id, name);
        }

        System.out.println("\nStudent Details: " + students);

        System.out.println("Get ID 101: " + students.get(101));

        System.out.println("Contains ID 101: " + students.containsKey(101));

        students.put(101, "Siva");

        students.remove(102);

        System.out.println("Size: " + students.size());

        System.out.println("Final Details:");

        for (Map.Entry<Integer, String> entry : students.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        sc.close();
    }
}
