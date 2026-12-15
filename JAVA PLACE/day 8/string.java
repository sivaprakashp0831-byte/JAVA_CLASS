import java.util.*;
public class string {
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        //string pool
        String name = "abc";
        String name1 ="abc";
        String name2= new String("abc");
        System.out.println(name);
        System.out.println(name1);
        System.out.println(name2);
        System.out.println(name==name1);                      //same
        System.out.println("compare reference "+(name==name2));
        System.out.println("compare actual value of string "+name.equals(name2));        //seperate object


    }
}
