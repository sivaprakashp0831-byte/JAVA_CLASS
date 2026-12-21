import java.util.Scanner;
class stu {
    private String name;
    private double mark;
    private String dept;
    public void setName(String name){
        this.name=name;
    }
    public String getName(){
        return name;
    }
    public void setmark(double mark){
        if(mark>=0 && mark<=100){
            this.mark=mark;
        }
        else{
            System.out.println("Invalid mark.");
        }
    }
    public double getmark(){
        return mark;
    }
    public void setdept(String dept){
        this.dept=dept;
    }
    public String getdept(){
        return dept;
    }
}
public class setget{
    public static void main(String[] args) {
        stu s1 = new stu();
        s1.setName("siva");
        s1.setmark(95.2);
        s1.setdept("CSE");
        System.out.println(s1.getName());
        System.out.println(s1.getmark());
        System.out.println(s1.getdept());
    }
}

