
import java.util.*;

public class TextEditor {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Vector<String> actions = new Vector<>();
        Stack<String> undoStack = new Stack<>();

        // Get actions from user
        System.out.print("Enter number of actions: ");
        int count = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < count; i++) {

            System.out.print("Enter action: ");
            String action = sc.nextLine();

            actions.add(action);
            undoStack.push(action);
        }

        // Display Vector
        System.out.println("Original Actions: " + actions);

        // Display latest action
        if (!undoStack.empty()) {
            System.out.println("Latest Action: " + undoStack.peek());
        } else {
            System.out.println("No actions available");
        }

        // Undo operation
        if (!undoStack.empty()) {
            System.out.println("Undo: " + undoStack.pop());
        } else {
            System.out.println("Nothing to undo");
        }

        System.out.println("After Undo: " + undoStack);

        // Add new action
        System.out.print("Enter new action: ");
        String newAction = sc.nextLine();

        undoStack.push(newAction);

        System.out.println("After Push: " + undoStack);

        // Search action
        System.out.print("Enter action to search: ");
        String search = sc.nextLine();

        int position = undoStack.search(search);

        if (position != -1) {
            System.out.println("Action found at position: " + position);
        } else {
            System.out.println("Action not found");
        }

        // Check empty
        if (undoStack.empty()) {
            System.out.println("Stack is empty");
        } else {
            System.out.println("Stack is not empty");
        }

        // Final display
        System.out.println("Final Stack: " + undoStack);
        System.out.println("Original Vector: " + actions);
        sc.close();
    }
}
