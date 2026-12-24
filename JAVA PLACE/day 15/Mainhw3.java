
import java.util.Scanner;

class Employee {

    String employeeName;

    Employee(String employeeName) {
        this.employeeName = employeeName;
    }

    void calculateSalary() {
        System.out.println("Calculating Salary");
    }
}

class FullTimeEmployee extends Employee {

    double basicSalary, bonus;

    FullTimeEmployee(String name, double basicSalary, double bonus) {
        super(name);
        this.basicSalary = basicSalary;
        this.bonus = bonus;
    }

    @Override
    void calculateSalary() {

        double totalSalary = basicSalary + bonus;

        System.out.println("Employee Name: " + employeeName);
        System.out.println("Employee Type: Full Time");
        System.out.println("Total Salary: " + totalSalary);
    }
}

class PartTimeEmployee extends Employee {

    double hoursWorked, hourlyRate;

    PartTimeEmployee(String name, double hoursWorked, double hourlyRate) {
        super(name);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    @Override
    void calculateSalary() {

        double totalSalary = hoursWorked * hourlyRate;

        System.out.println("Employee Name: " + employeeName);
        System.out.println("Employee Type: Part Time");
        System.out.println("Total Salary: " + totalSalary);
    }
}

public class Mainhw3{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter full-time employee name: ");
        String fullName = sc.nextLine();

        System.out.print("Enter basic salary: ");
        double basicSalary = sc.nextDouble();

        System.out.print("Enter bonus: ");
        double bonus = sc.nextDouble();

        sc.nextLine();

        System.out.print("Enter part-time employee name: ");
        String partName = sc.nextLine();

        System.out.print("Enter hours worked: ");
        double hours = sc.nextDouble();

        System.out.print("Enter hourly rate: ");
        double rate = sc.nextDouble();

        Employee employee;

        employee = new FullTimeEmployee(fullName, basicSalary, bonus);
        employee.calculateSalary();

        System.out.println();

        employee = new PartTimeEmployee(partName, hours, rate);
        employee.calculateSalary();

        sc.close();
    }
}
