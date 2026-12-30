import java.util.*;
class Student implements Comparable<Student>{
    int id;
    String name;
    int mark;
    Student(int id,String name,int mark){
        this.id=id;
        this.name=name;
        this.mark=mark;
    }
    public int compareTo(Student other){
        return this.id-other.id;
    }
}
public class SortWithClass {
    public static void main(String[] args) {
        ArrayList<Student> stu = new ArrayList<>();
        stu.add(new Student(5,"jason",59));
        stu.add(new Student(3,"ram",78));
        stu.add(new Student(4,"ragu",67));
        stu.add(new Student(2,"nova",88));
        stu.add(new Student(1,"siva",100));
        System.out.println("Student details sorted with id");
        Collections.sort(stu);
        for(Student i:stu){
            System.out.println(i.id+" "+i.name+" "+i.mark);
        }
        System.out.println("Student details in reverse Order");
        Collections.sort(stu,Collections.reverseOrder());
        for(Student i:stu){
            System.out.println(i.id+" "+i.name+" "+i.mark);
        }
        

    }
}
