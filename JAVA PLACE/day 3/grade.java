import java.util.Scanner;
public class grade {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("mark: ");
        int mark = input.nextInt();
        if (mark>=90 && mark<=100){
            System.out.println("grade: A");
        }
        else if(mark>=80 && mark<90){
             System.out.println("grade: B");
        }
        else if(mark>=70 && mark<80){
             System.out.println("grade: C");
        }
        else if(mark>=60 && mark<70){
             System.out.println("grade: D");
        }
        else if(mark>=50 && mark<60){
             System.out.println("grade: E");
        }
        else if(mark>=0 && mark<50){
             System.out.println("Fail.");
        }
        else{
            System.out.println("Invalid input.");
        }
        input.close();
    }
}
