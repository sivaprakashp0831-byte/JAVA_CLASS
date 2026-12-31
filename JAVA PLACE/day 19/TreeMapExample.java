
import java.util.*;
public class TreeMapExample {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        TreeMap<Integer, String> employees = new TreeMap<>();

        System.out.print("Enter number of employees: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {

            System.out.print("Enter employee ID: ");
            int id = sc.nextInt();

            System.out.print("Enter employee name: ");
            String name = sc.next();

            employees.put(id, name);
        }

        System.out.println("\nEmployee Details: " + employees);

        System.out.println("Get Employee: " + employees.get(101));

        System.out.println("First Key: " + employees.firstKey());

        System.out.println("Last Key: " + employees.lastKey());

        System.out.println("Higher Key: " + employees.higherKey(101));

        System.out.println("Lower Key: " + employees.lowerKey(103));

        employees.remove(102);

        System.out.println("Size: " + employees.size());

        System.out.println("\nFinal Employee Details:");

        for (Map.Entry<Integer, String> entry : employees.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        sc.close();
    }
}
