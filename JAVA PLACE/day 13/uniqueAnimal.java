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

public  class uniqueAnimal{
    public static void main(String[] args) {
        dog d = new dog();
        d.eat();
        d.bark();
    }
}