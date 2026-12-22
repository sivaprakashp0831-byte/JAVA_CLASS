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
class cat extends animal{
    void meow(){
        System.out.print("cat is meowing");
    }
}
public class hierarchical1 {
    public static void main(String[] args) {
        dog d = new dog();
        d.eat();
        d.bark();
        System.out.println("------------------");
        cat c = new cat();
        c.eat();
        c.meow();

    }
}
