
import java.util.*;

public class LinkedHashMapExample {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        LinkedHashMap<Integer, String> products = new LinkedHashMap<>();

        System.out.print("Enter number of products: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {

            System.out.print("Enter product ID: ");
            int id = sc.nextInt();

            System.out.print("Enter product name: ");
            String name = sc.next();

            products.put(id, name);
        }

        System.out.println("\nProduct Details: " + products);

        System.out.println("Get Product: " + products.get(101));

        System.out.println("Contains ID: " + products.containsKey(101));

        products.put(104, "Laptop");

        products.remove(102);

        System.out.println("Size: " + products.size());

        System.out.println("\nFinal Product Details:");

        for (Map.Entry<Integer, String> entry : products.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        sc.close();
    }
}
