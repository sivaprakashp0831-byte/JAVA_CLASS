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
class puppy extends dog{
    void weep(){
        System.out.print("puppy is weeping");
    }
}
public class multilevel1 {
    public static void main(String[] args) {
        puppy d = new puppy();
        d.eat();
        d.bark();
        d.weep();
    }
}