import java.util.*;

public class collectionSort {
    public static void main(String[] args) {
        ArrayList<Integer> marks = new ArrayList<>();
        marks.add(10);
        marks.add(30);
        marks.add(20);
        marks.add(35);
        marks.add(15);
        System.out.println("before Sort:"+marks);
        Collections.sort(marks);
        System.out.println("Sorted marks: "+marks);
        Collections.sort(marks,Collections.reverseOrder());
        System.out.println("Reversed order: "+marks);
    }
}
