import java.util.Scanner;
class area{
    void areacal(){
        System.out.println("calculating area");
    }
}
class circle extends area{
    circle(double r){
        double radius = r;

    }
    double areacal(double radius) {
        double area1 = 3.14*radius*radius;
        System.out.println("area of circle: "+area1);
        return area1;
    }
    
}
class rec extends area{
    rec(double l,double b){
        double length = l;
        double breadth = b;

    }
    double areacal(double length,double breadth) {
        double area2 = length*breadth;
        System.out.println("area of rectangle: "+area2);
        return area2;
    }
}
class tri extends area{
    tri(double h,double b){
        double height = h;
        double base = b;

    }
    double areacal(double height,double base) {
        double area3 = 0.5*height*base;
        System.out.println("area of triangle: "+area3);
        return area3;
    }
    
}
public class highArea {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("enter a radius: ");
        double r= input.nextDouble();
        System.out.print("enter a length: ");
        double l= input.nextDouble();
        System.out.print("enter a breadth: ");
        double br= input.nextDouble();
        System.out.print("enter a height: ");
        double h= input.nextDouble();
        System.out.print("enter a base: ");
        double b= input.nextDouble();
        circle circle = new circle(r);
        rec rectangle = new rec(l, br);
        tri triangle = new tri(h,b);
        double a1=circle.areacal(r);
        double a2 = rectangle.areacal(h, br);
        double a3= triangle.areacal(h, a2);
         System.out.println("------------greatest--------------");
        if(a1>a2 && a1>a3){
            System.out.println("circle is greatest "+a1);
        }
        else if(a2>a1 && a2>a3){
            System.out.println("rectangle is greatest "+a2);
        }
        else if(a3>a1 && a3>a1){
            System.out.println("triangle is greatest "+a3);
        }
        else{
            System.out.println("invalid or same area's");
        }

    }
}
