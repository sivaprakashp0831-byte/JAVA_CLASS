public class stringBuilder {
    public static void main(String[] args){
        StringBuilder str = new StringBuilder("Hello");
        System.out.println(str+" world");
        str.append(" world.");
        System.out.println(str);
        str.insert(11,'!');
        System.out.println(str);
        str.delete(5,11);
        System.out.println(str);
        str.deleteCharAt(6);
        System.out.println(str);
        str.reverse();
        System.out.println(str);
        System.out.println(str.length());
        System.out.println(str.charAt(0));
        System.out.println(str.capacity());
        str.replace(0,6,"Hello!");
        System.out.println(str);
        str.setCharAt(5,' ');
        System.out.println();
    }
}
