public class string2 {
    public static void main(String[] args) {
        String name = "java";
        name.concat("Programming");            //it try to modify string but hold only orgin string
        System.out.println(name);   //output:java only because string is immutable
        //for concat
        String name1 = "java";
        name1=name1.concat(" programming");   //here assigning modified string in same string
        System.out.println(name1);

    }
}
