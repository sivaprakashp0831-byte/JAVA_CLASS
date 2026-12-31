public class geneticMethod{               //<type parameter> not in class becuase here we don't need it for class
    public static <t> void display(t value){
        System.out.println("Value: "+value);
    }
    public static void main(String[] args) {
        display(100);
        display("siva");
        display(20.6);
        display(true);
    }
}
