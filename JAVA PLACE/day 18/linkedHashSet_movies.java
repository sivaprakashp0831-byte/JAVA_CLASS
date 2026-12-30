import java.util.LinkedHashSet;
import java.util.Scanner;

public class linkedHashSet_movies {
    public static void main(String[] args) {
        LinkedHashSet<String> movies = new LinkedHashSet<>();
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number of movies: ");
        int n = input.nextInt();
        System.out.println("----Enter "+n+" movie----");
        for(int i=0 ;i<n;i++){
            System.out.print("Enter Movie "+(i+1)+" : ");
            String movie = input.next();
            movies.add(movie);
        }
        
        System.out.println("Enter movie to check whether it present or not: ");
        String check = input.next();
        if(movies.contains(check)){
            System.out.println("That movie available");
        }
        else{
            System.out.println("That movie not available");
        }
        System.out.println("All available movies: "+movies);
    }    
}
