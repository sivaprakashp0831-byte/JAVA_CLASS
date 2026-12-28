class calc{
    int add(int a,int b){
        return a+b;
    }
    int add(int a,int b, int c){
        return  a+b+c;
    }
    double add(double a,double b){
        return a+b;
    }
    double add(int a,double b){
        return a+b;
    }
    double add(double a,int b){
        return a+b;
    }
}
public class compileTime {
    public static void main(String[] args) {
        calc a1 = new calc();
        System.out.println(a1.add(10,20));
        System.out.println(a1.add(10,20,30));
        System.out.printf("%.2f",a1.add(10.2,20.2));
        System.out.println();
        System.out.printf("%.2f",a1.add(10,20.5));
        System.out.println();
        System.out.printf("%.2f",a1.add(20.3,10));
    }
}
