class animal{
    void sound(){
        System.out.println("Animal makes a sound");
    }
}
class dog extends animal{
    @Override
    void sound(){
        super.sound();
        System.out.println("Dog barks");
        
    }
}
class cat extends animal{
    @Override
    void sound(){
        System.out.println("Cat meows");
    }
}
public class overRiding {
    public static void main(String[] args) {
        dog d = new dog();
        d.sound();
        cat c = new cat();
        c.sound();
    }
}
