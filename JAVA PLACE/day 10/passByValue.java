public class passByValue{
    
    static void method(String n,int a){
        n = "raj";                   //local variable (accessed only within methods)
        a = 18;                      //local variable (accessed only within methods)
        System.out.println("-----at method------");
        System.out.println(n);           
        System.out.println(a);
    }
    public static void main(String[] args) {
        int age=20;
        String name="ravi";   //instant variable                                 static variable(static name)
        System.out.println("-------before method-----");
        System.out.println(name);
        System.out.println(age);
        method(name,age);                  //after method value won't change original value because variable inside method is local , so it is accessed within it, when region end it 
        System.out.println("--------after method-------");
        System.out.println(name);
        System.out.println(age);
    }
}
