
import java.io.FileReader;               //used while accessing file

public class Main {
    public static void main(String[] args) {
        try {
            FileReader file = new FileReader("text.txt");
            System.out.println("File opened");
        } catch (Exception e) {                                         //execute when file is not found
            System.out.println("File not found");
        }
    }
}
