
import java.util.*;

public class EmployeeTreeMap {
    public static void main(String[] args) {

        TreeMap<Integer, String> employees = new TreeMap<>();

        // Adding employee records
        employees.put(104, "David");
        employees.put(102, "Bala");
        employees.put(101, "Arun");
        employees.put(103, "Charan");

        // Display all employees
        System.out.println("All Employee Records:");
        for(Map.Entry<Integer, String> entry : employees.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }

        // get()
        System.out.println("\nEmployee ID 102: " + employees.get(102));

        // containsKey()
        System.out.println("Contains ID 103: " + employees.containsKey(103));

        // containsValue()
        System.out.println("Contains David: " + employees.containsValue("David"));

        // Updating employee
        employees.put(103, "Karthik");

        // putIfAbsent()
        employees.putIfAbsent(105, "Ezhil");

        // getOrDefault()
        System.out.println("ID 106: " + employees.getOrDefault(106, "Not Found"));

        // replace()
        employees.replace(101, "Arun Kumar");

        // remove()
        employees.remove(104);

        // size()
        System.out.println("Total Employees: " + employees.size());

        // firstKey()
        System.out.println("First Key: " + employees.firstKey());

        // lastKey()
        System.out.println("Last Key: " + employees.lastKey());

        // higherKey()
        System.out.println("Higher Key than 102: " + employees.higherKey(102));

        // lowerKey()
        System.out.println("Lower Key than 102: " + employees.lowerKey(102));

        // ceilingKey()
        System.out.println("Ceiling Key: " + employees.ceilingKey(102));

        // floorKey()
        System.out.println("Floor Key: " + employees.floorKey(102));

        // keySet()
        System.out.println("Employee IDs: " + employees.keySet());

        // values()
        System.out.println("Employee Names: " + employees.values());

        // Display final records
        System.out.println("\nFinal Employee Records:");
        employees.forEach((id, name) ->
            System.out.println(id + " = " + name));

        // isEmpty()
        System.out.println("Is Empty: " + employees.isEmpty());

        // clear()
        // employees.clear();
    }
}
