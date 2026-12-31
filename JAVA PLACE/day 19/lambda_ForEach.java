import java.util.*;
public class lambda_ForEach {
    public static void main(String[] args) {
        ArrayList<String> name = new ArrayList<>();
        name.add("siva");
        name.add("raj");
        name.add("ravi");
        name.add("ram");
        name.forEach(n->System.out.println("Name: "+n));
    }
}
