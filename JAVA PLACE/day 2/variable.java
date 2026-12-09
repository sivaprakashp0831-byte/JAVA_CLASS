public class variable{
    public static void main(String[] args) {
        String name = "siva";
        int age = 18;
        System.err.println("age: "+age);
        System.err.println("name: "+name);
        //if declare data type for 2 variable with same name , it shows error
        age=19;  //while modify don't declare data type
        System.err.println("age: "+age);
    }
}