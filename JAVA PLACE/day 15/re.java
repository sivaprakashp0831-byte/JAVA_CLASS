import java.util.Scanner;

class Employee {
    protected String name;
    protected double baseSalary;

    Employee(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }

    double calculateSalary() {
        return baseSalary;
    }
}

class Manager extends Employee {

    Manager(String name, double baseSalary) {
        super(name, baseSalary);
    }

    @Override
    double calculateSalary() {
        return baseSalary * 1.20;
    }
}

class Intern extends Employee {

    Intern(String name, double baseSalary) {
        super(name, baseSalary);
    }

    @Override
    double calculateSalary() {
        return baseSalary * 0.50;
    }
}

public class re {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        Employee[] staff = new Employee[n];

        for (int i = 0; i < n; i++) {

            String type = sc.next();
            String name = sc.next();
            double salary = sc.nextDouble();

            if (type.equals("E")) {
                staff[i] = new Employee(name, salary);
            }
            else if (type.equals("M")) {
                staff[i] = new Manager(name, salary);
            }
            else if (type.equals("I")) {
                staff[i] = new Intern(name, salary);
            }
        }

        double total = 0;

        for (int i = 0; i < n; i++) {

            double salary = staff[i].calculateSalary();

            System.out.printf("%s %.2f%n",staff[i].name, salary);

            total += salary;
        }

        System.out.printf("Total %.2f%n", total);

        sc.close();
    }
}
