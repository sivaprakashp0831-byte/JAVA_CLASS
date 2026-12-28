import java.util.*;
public class method_throw {
    static void checkAge(int age) throws Exception{
        if(age<18){
            throw new Exception("Not eligible");              //it not print , it only throw , if catch call it . it will be printed
        }
        System.out.println("Eligible for registration");
    }
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter age: ");
        int age = input.nextInt();
        try{
            checkAge(age);
        }
        catch(Exception e){
            System.out.println(e.getMessage());     //print 'not eligible ' which is thrown from checkAge method
            System.out.println("Error");            //normally print 'error'
        }
        input.close();
    }
}
