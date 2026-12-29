import java.util.*;
public class cityArrayList {
    public static void main(String[] args) {
        ArrayList<String> city = new ArrayList<>();
        city.add("covai");
        city.add("madurai");
        city.add("erode");
        city.remove(1);
        System.out.println("Cities: "+city);
        System.out.println("Number of cities: "+city.size());
    }
}
