import java.util.*;
public class random{
    public static void main (String[] args){
        Random r = new Random();
        int number = r.nextInt(11);
        System.out.println("Computer selection:"+number);
    }
}
