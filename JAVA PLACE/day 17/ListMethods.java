import java.util.*;
public class ListMethods {
    public static void main(String[] args) {
        List<String> product = new ArrayList<>();
        product.add("apple");
        product.add("milk");
        product.add("bread");
        product.add("sugar");
        product.add("salt");
        product.add("pepper");
        System.out.println("Products: "+product);
        product.set(1,"curd");
        System.out.println("Updated Products: "+product);
        boolean check=product.contains("salt");
        System.out.println("'Salt' present in product: "+check);
        product.remove(3);
        System.out.println("Products After remove(final): "+product);
        System.out.println("Number of Product: "+product.size());
    }
}
