class fruit{
    String name = "mango";
}
class red extends fruit{
    String name="apple";
    void display(){
        System.out.println("without super key: "+name);
        System.out.println("with super key: "+super.name);
    }
}
public class superkey {
    public static void main(String[] args) {
        red f  = new red();
        f.display();
    }
}
