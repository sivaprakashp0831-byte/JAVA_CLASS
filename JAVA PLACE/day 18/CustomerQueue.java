
import java.util.*;

public class CustomerQueue {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        LinkedList<String> queue = new LinkedList<>();

        queue.add("Arun");
        queue.add("Banu");
        queue.add("Charan");
        queue.add("Divya");

        System.out.println("Initial Queue: " + queue);

        // Add at beginning
        System.out.print("Enter first customer: ");
        String first = sc.nextLine();

        queue.addFirst(first);
        System.out.println("After addFirst: " + queue);

        // Add at end
        System.out.print("Enter last customer: ");
        String last = sc.nextLine();

        queue.addLast(last);
        System.out.println("After addLast: " + queue);

        // Display first and last
        System.out.println("First: " + queue.peekFirst());
        System.out.println("Last: " + queue.peekLast());

        // Serve next customer
        String served = queue.poll();

        if (served != null) {
            System.out.println("Served: " + served);
        } else {
            System.out.println("Queue is empty");
        }

        System.out.println("After Serving: " + queue);

        // Remove last customer
        if (!queue.isEmpty()) {
            System.out.println("Removed: " + queue.removeLast());
        } else {
            System.out.println("Queue is empty");
        }

        System.out.println("After Removing: " + queue);

        // Search customer
        System.out.print("Enter customer to search: ");
        String search = sc.nextLine();

        System.out.println("Customer Present: " +
                queue.contains(search));

        // Final queue
        System.out.println("Remaining Queue: " + queue);

        if (queue.isEmpty()) {
            System.out.println("Queue is empty");
        } else {
            System.out.println("Queue is not empty");
        }
        sc.close();
    }
}
