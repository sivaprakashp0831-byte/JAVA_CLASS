abstract class vehicle{
    void start(){
        System.out.println("vehicle is started");
    }
}
class car extends vehicle {
    void drive(){
        System.out.println("car is moving.");
    }
}
public class abstractVehi{
    public static void main(String[] args) {
        car c = new car();
        c.start();
        c.drive();
    }
}
