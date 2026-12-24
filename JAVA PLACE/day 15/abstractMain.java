import java.util.*;
abstract class vehicle{
    String brand;
    vehicle(String brand){
        this.brand=brand;
    }
    void display(){
        System.out.println("-----vehicle-----");
    }
    abstract void fuelType();
}
class car extends vehicle{
    car(String b1){
        super(b1);
    }
    void display(){
        System.out.println("----car-----");
        System.out.println("Brand: "+brand);
        fuelType();
    }
    void fuelType(){
        System.out.println("Diesel");
    }
}
class bike extends vehicle{
    bike(String b1){
        super(b1);
    }
    void display(){
        System.out.println("----bike-----");
        System.out.println("Brand: "+brand);
        fuelType();
    }
    void fuelType(){
        System.out.println("Petrol");
    }
}
public class abstractMain {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("enter car brand: ");
        String b1 = input.nextLine();
        System.out.print("enter bike brand: ");
        String b2 = input.nextLine();
        vehicle car1= new car(b1);
        car1.display();
        vehicle bike1 = new bike(b2);
        bike1.display();

    }
}
