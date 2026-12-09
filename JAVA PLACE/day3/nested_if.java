import java.util.Scanner;
public class nested_if {
    public static void main(String[] args) {
       Scanner input=new Scanner(System.in) ;
       System.out.print("mark: ");
       int mark = input.nextInt();
       if (mark>=35){
        System.out.print("Studet is passed");
        if (mark>=90){
            System.out.print(" and distiction");
        }
        else{
            System.out.print(" and not distiction");
        }
       }
       else{
        System.out.print("Student is not passed");
       }
       input.close();

    }
}
