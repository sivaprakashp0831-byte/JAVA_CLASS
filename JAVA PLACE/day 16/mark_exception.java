import java.util.*;
class invalidMarkException extends Exception{

    invalidMarkException(String message) {
        super(message);
    }
}
public class mark_exception {
    static void checkMark(double mark) throws invalidMarkException{
        if(mark<0 || mark>100){
            throw new invalidMarkException("Error: Mark should be within 0 to 100");
        }
        if (mark>40) {
            System.err.println("Student pass");
        }
        else{
            System.err.println("Student fail");
        }
    }
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a mark: ");
        double mark = input.nextDouble();
        try {
            checkMark(mark);
        } catch (invalidMarkException e) {
            System.err.println(e.getMessage());
        }
        System.err.println("Program completed");
        input.close();

    }
}
