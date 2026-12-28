abstract class animal {
    abstract void sound();
}
class dog extends animal{
    @Override
    void sound(){
        System.out.println("Dog barks");
    }

}
class cat extends animal{
    @Override
    void sound(){
        System.out.println("Cat meows");
    }
}
public class abstractMethod {
    public static void main(String[] args) {
        dog d = new dog();
        d.sound();
        cat c = new cat();
        c.sound();
    }
}
