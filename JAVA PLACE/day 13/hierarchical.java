class student{
    String name="siva";
    void display_student(){
        System.out.println("student name: "+name);
    }
}
class teacher extends student{
    String staffName="goku";
    void teacher_name(){
        System.out.println("teacher name: "+staffName);
    }
}
class dept extends student{
    String dept="ai&ds";
    void dept_name(){
        System.out.println("depart name: "+dept);
    }
}
public class hierarchical {
    public static void main(String[] args) {
        teacher t = new teacher();
        t.teacher_name();
        t.display_student();
        System.out.println("-----------------");
        dept d = new dept();
        d.display_student();
        d.dept_name();
        student s = new student();
    }
}
