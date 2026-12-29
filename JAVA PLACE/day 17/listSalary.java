import java.util.*;
public class listSalary {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Double> salary = new ArrayList<>();
        System.out.print("Enter a number of salary: ");
        int n = input.nextInt();
        double sal;
        for(int i=0;i<n;i++){
            sal=input.nextDouble();
            salary.add(sal);
        }
        System.out.println("Salaries: "+salary);
        System.out.println("Size of salary list: "+salary.size());
        boolean check = salary.contains(25000.0);
        System.out.println("25000.0 present in salary: "+check);
        salary.set(n-1,50000.0);
        System.out.println("salary after update: "+salary);
        salary.remove(n-1);
        System.out.println("salaries after removing last salary: "+salary+" and now size is: "+salary.size());
        input.close();
    }
}
