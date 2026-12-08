public class logical{
    public static void main(String[] args){
        int age=19;
        boolean indian=true;
        boolean check=(age>=18 && indian);
        System.out.println("volt: "+check);
        age =20;
        boolean ai=true;
        check=(age>25 || ai);
        System.out.println("eligible: "+check);
        boolean ageless18=true;
        System.out.println("adult: "+!ageless18);
    }
}