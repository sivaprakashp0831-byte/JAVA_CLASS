class parent{
    void display(){
        System.out.println("parent class method.");
    }
}
class child extends parent{
    void display(){
        System.out.println("child class method,");
    }
    void show(){
        display();
        super.display();
    }
}
public class supermethod {
    public static void main(String[] args) {
        child s1 = new child();
        s1.show();
    }
}
