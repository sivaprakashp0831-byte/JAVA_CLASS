public class callbyobject {
    String name;
    static void changename(callbyobject s){
        s.name="XYz";
    }
    public static void main(String[] args) {
        callbyobject s1= new callbyobject();
        s1.name="AbC";
        System.out.println("Before: "+s1.name);
        changename(s1);
        System.out.println("After: "+s1.name);
    }
}