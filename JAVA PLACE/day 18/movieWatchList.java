
import java.util.*;

public class movieWatchList{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> movies = new ArrayList<>();

        movies.add("Vikram");
        movies.add("Jailer");
        movies.add("Leo");
        movies.add("Master");

        System.out.println("Initial Movies: " + movies);

        // Add movie at a position
        System.out.print("Enter movie name: ");
        String name = sc.nextLine();

        System.out.print("Enter position: ");
        int position = sc.nextInt();
        sc.nextLine();

        if (position >= 0 && position <= movies.size()) {
            movies.add(position, name);
        } else {
            System.out.println("Invalid position");
        }

        System.out.println("After Adding: " + movies);

        // Remove movie
        System.out.print("Enter movie to remove: ");
        String removeName = sc.nextLine();

        if (movies.remove(removeName)) {
            System.out.println("Movie removed");
        } else {
            System.out.println("Movie not found");
        }

        // Search movie
        System.out.print("Enter movie to search: ");
        String searchName = sc.nextLine();

        System.out.println("Present: " +
                movies.contains(searchName));

        // Get movie using index
        System.out.print("Enter index: ");
        int index = sc.nextInt();

        if (index >= 0 && index < movies.size()) {
            System.out.println("Movie: " + movies.get(index));
        } else {
            System.out.println("Invalid index");
        }

        // Sort movies
        Collections.sort(movies);

        System.out.println("Sorted Movies: " + movies);

        // Final size
        System.out.println("Total Movies: " + movies.size());
        sc.close();
    }
}
