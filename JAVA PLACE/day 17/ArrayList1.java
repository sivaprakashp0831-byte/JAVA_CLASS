import java.util.*;
public class ArrayList1 {
    public static void main(String[] args) {
        ArrayList<Integer> marks = new ArrayList<>();     //arrayList should not be class name
        marks.add(10);
        marks.add(20);
        marks.add(30);
        marks.add(40);
        System.out.println("List: "+marks);
        System.out.println("Size: "+marks.size());
    }
}
