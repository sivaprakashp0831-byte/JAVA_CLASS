abstract class Food{
     // Instance variable
     String foodName;
     //Constructor
     Food(String foodName){
        this.foodName = foodName;
     }
     // Abstract method
     abstract void prepareFood();
}
// Child class
class Pizza extends Food{
    //Constructor
    Pizza(){
        super("Pizza");
    }
    //
    @Override
    void prepareFood(){
        System.out.println("Preparing: "+foodName);
        System.out.println("Adding cheese");
        System.out.println(foodName+" ready!");
    }
}
class Burger extends Food{
    //Constructor
    Burger(){
        super("Burger");
    }
    //
    @Override
    void prepareFood(){
        System.out.println("Preparing"+ foodName);
        System.out.println("Adding veggies");
        System.out.println(foodName+" ready!");
    }
}
public class food_ {
    public static void main(String[] args) {
        Food f1 = new Pizza();
        Food f2 = new Burger();

        //Calling
        f1.prepareFood();
        System.out.println();
        f2.prepareFood();
    }
}

