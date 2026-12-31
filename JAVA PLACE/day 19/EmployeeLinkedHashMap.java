
import java.util.*;

public class EmployeeLinkedHashMap {
    public static void main(String[] args) {

        Map<Integer, String> employees = new LinkedHashMap<>();

        // Adding employee records
        employees.put(101, "Arun");
        employees.put(102, "Bala");
        employees.put(103, "Charan");
        employees.put(104, "David");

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
        System.out.println("Contains Bala: " + employees.containsValue("Bala"));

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
