class access_modifier{
    private int salary = 200000;
    int age=20;
    public String college="NGP";
    protected String dept = "IT";
    public void display(){
        System.out.println("-----------inside class-----------");
        System.out.println("salary: "+salary);
        System.out.println("age: "+age);
        System.out.println("college: "+college);
        System.out.println("department: "+dept);
    }
}
public class access_mod{
    public static void main(String[] args) {
        access_modifier s1 = new access_modifier();
        s1.display();
        System.out.println("-----------outside class-----------");
        System.out.println("age: "+s1.age);
        System.out.println("college: "+s1.college);
        System.out.println("department: "+s1.dept);
        //System.out.println(s1.salary);


    }
}

