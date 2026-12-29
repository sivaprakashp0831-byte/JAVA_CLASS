import java.util.*;
public class linkedListMovieCollection {
    public static void main(String[] args){
        LinkedList<String> movies = new LinkedList<>();
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number of movies: ");
        int n = input.nextInt();
        for(int i=0;i<n;i++){
            String movie=input.next();
            movies.add(movie);
        }
        System.out.println("Movies are: "+movies);
        movies.addFirst("doomsday");
        System.out.println("After adding movie at first: "+movies);
        movies.addLast("deadpool");
        System.out.println("After adding movie at Last: "+movies);
        System.out.println("After peek: "+movies.peek());
        System.out.println("After poll: "+movies.poll());
        System.out.println("'ironman' movies contains: "+movies.contains("ironman") );
        System.out.println("total number of movies: "+movies.size());
        System.out.println("Final movies: "+movies);
        input.close();

    }
}
