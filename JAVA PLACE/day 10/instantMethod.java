public class instantMethod {
    String name;
    static void displaycollege(){
        System.out.println("DRNGP");
    }
    void displayName(){
        System.out.println("Name: "+name);
    }
    public static void main(String[] args) {
        instantMethod.displaycollege();
        instantMethod s1=new instantMethod();
        s1.name="raj";
        s1.displayName();
        instantMethod s2=new instantMethod();
        s2.name="ravi";
        s2.displayName();
    }
}

