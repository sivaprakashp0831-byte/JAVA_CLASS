public class constant{
    public static void main(String[] args) {
        final double pi=3.14; //final keyword is used to declare constant variable
        System.err.println("pi: "+pi);
         //error because pi is constant variable if pi=3.1452;
        int rad=5;
        double area=pi*rad*rad; 
        System.out.println("area: "+area);
    }
}