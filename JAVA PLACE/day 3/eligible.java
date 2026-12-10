import java.util.Scanner;
public class eligible {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("citizen: ");
        String citizen=input.nextLine();
        System.out.print("age: ");
        int age = input.nextInt();
        if(age>=18){
            System.out.println("you are major");
            if("INDIA".equals(citizen) || "india".equals(citizen)){
                System.out.println("you are eligible for voting,");
            }
            else{
                System.out.println("you are not eligible for voting in india.");
            }
        }
        else{
            System.out.println("you are minor");
        }
        input.close();
    }
}
