class animal{
    void eat(){
        System.out.println("animal is eating");
    }
}
class dog extends animal{
    void bark(){
        System.out.println("dog is barking");
    }
}
class run extends dog{
    void run(){
        System.out.print("it rununnig faster");
    }
}
public class multilevel {
    public static void main(String[] args) {
        run d = new run();
        d.eat();
        d.bark();
        d.run();
    }
}
