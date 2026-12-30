import java.util.*;
public class Map_Key {
    public static void main(String[] args) {
        Map<Integer, String> students = new HashMap<>();
        students.put(101,"ABC");
        students.put(102,"XYZ");
        students.put(103,"AAA");
        students.put(104,"YYY");

        System.out.println("Display all students records");
        for(Map.Entry<Integer, String> entr : students.entrySet()){
            System.out.println(entr.getKey() + " = "+ entr.getValue());
            System.out.println(students.get(102));
            System.out.println(students.containsKey(103));
            students.put(103,"EEE");
            System.out.println(students.get(103));

        }
        
    }
}