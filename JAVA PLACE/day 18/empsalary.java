import java.util.* ;
class Employee implements Comparable<Employee> {
  int empid;
  String name;
  int salary;
  Employee(int empid, String name, int salary) {
    this.empid = empid;
    this.name = name;
    this.salary = salary;
    }
    public int compareTo(Employee e) {
      return this.salary - e.salary; // Sort by marks in ascending order
    }
    
}
public class empsalary {
    public static void main(String[] args) {
        ArrayList<Employee> Employees = new ArrayList<>();
        Employees.add(new Employee(1, "Akil", 25000));
        Employees.add(new Employee(2, "Bob", 10000));
        Employees.add(new Employee(3, "Charlie", 12000));
        Employees.add(new Employee(4, "Priya", 60500));
        for (Employee e : Employees) {
            System.out.println(e.empid + " " + e.name + " " + e.salary);
        }
        Collections.sort(Employees);
        System.out.println("Students sorted by marks");
        for (Employee e : Employees) {
            System.out.println(e.empid + " " + e.name + " " + e.salary);
        }
    }
}
