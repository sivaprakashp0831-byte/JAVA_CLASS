import java.util.*;
public class employee {
    String name;
    double sal;
    void display(){
        System.out.println("highest salary person is: ");
        System.err.println("name: "+name);
        System.out.println("salary: "+sal);
    }
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        employee e1 = new employee();
        System.out.print("emp1 name: ");
        e1.name=input.nextLine();
        System.out.print("emp1 salary: ");
        e1.sal=input.nextInt();
        input.nextLine();
        employee e2 = new employee();
        System.out.print("emp2 name: ");
        e2.name=input.nextLine();
        System.out.print("emp2 salary: ");
        e2.sal=input.nextInt();
        if(e1.sal>e2.sal){
            e1.display();
        }
        else{
            e2.display();
        }


    }
} 
