class vehicle{
    void start(){
        System.out.println("vehicle starts");
    }
}
class car extends vehicle{
    @Override
    void start(){
        super.start();
        System.out.println("car starts");
    }
}
class bike extends vehicle{
    @Override
    void start(){
        System.out.println("bike starts");
    }
}
class bus extends vehicle{
    @Override
    void start(){
        System.out.println("bus starts.");
    }
}
public class vehic {
    public static void main(String[] args) {
        car c = new car();
        bike bi = new bike();
        bus b = new bus();
        c.start();
        bi.start();
        b.start();
    }
}
