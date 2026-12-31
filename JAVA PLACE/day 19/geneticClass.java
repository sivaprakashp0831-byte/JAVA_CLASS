class box<t>{
    t value;
    box(t value){
        this.value=value;
    }
    void display(){
        System.out.println("Display: "+value);
    }
    t re(){
        return value;
    }
}
public class geneticClass {
    public static void main(String[] args) {
        box<Integer> obj1 = new box(100);
        box<String> obj2 = new box("SIVA");
        obj1.display();
        obj2.display();
        System.out.println("Return Value: "+obj1.re());
        System.out.println("Return Value: "+obj2.re());
    }
}
