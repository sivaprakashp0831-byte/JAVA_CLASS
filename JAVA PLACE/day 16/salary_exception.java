import java.util.*;
public class salary_exception {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter salary: ");
        int salary = input.nextInt();
        System.out.print("Enter bonus: ");
        int bonus = input.nextInt();
        try{
            int check=salary/bonus;
            System.out.println("Total Salary: "+(salary+bonus));
        }
        catch(ArithmeticException e){
            System.out.println("Error");
        }
        System.out.println("program completed");
        input.close();
    }
}
