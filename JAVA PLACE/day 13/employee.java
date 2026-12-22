class employees {
    public String name;
    public int id;
    public double salary;
    public String post;
    void display(){
        System.out.println("Employee name: "+name);
        System.out.println("Employee id: "+id);
        System.out.println("Employee salary: "+salary);
        System.out.println("Employee post: "+post);
    }
}
class developer extends employees{
    developer() {
        name="siva";
        id=101;
        salary=100000.0;
        post="developer";
    }
    
}
class manager extends employees{
    manager(){
        name="goku";
        id=102;
        salary=100787.0;
        post="manager";
    }
}
public class employee{
    public static void main(String[] args) {
        developer d = new developer();
        manager m = new manager();
        d.display();
        m.display();


    }
}

