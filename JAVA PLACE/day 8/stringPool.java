public class stringPool {
    public static void main(String[] args) {
        String name = "java";
        String name1 = "java";
        String name2 = "java";
        String name3 = new String("java");
        String name4 = new String("python");
        String name6 = "JAVA";
        System.out.println(name==name1);
        System.out.println(name==name3);
        System.out.println(name==name6);
        System.out.println(name3==name4);
        System.out.println(name.equals(name1));
        System.out.println(name.equals(name3));
        System.out.println(name3.equals(name4));
        System.out.println(name.equalsIgnoreCase(name6)+" "+name.equals(name6));

    }
}
