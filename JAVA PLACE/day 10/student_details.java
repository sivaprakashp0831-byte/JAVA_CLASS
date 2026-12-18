public class student_details {
    String name;
    int roll_no;
    int mark;
    void display(){
        System.out.println("name: "+name);
        System.out.println("roll number: "+roll_no);
        System.out.println("mark: "+mark);
    }
    public static void main(String[] args){
        student_details s1 = new student_details();
        s1.name="siva";
        s1.roll_no=92;
        s1.mark=98;
        s1.display();
    }
}
