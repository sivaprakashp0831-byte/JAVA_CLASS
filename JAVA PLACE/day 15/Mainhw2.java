
import java.util.Scanner;

class Shape {

    void calculateArea() {
        System.out.println("Calculating Area");
    }
}

class Circle extends Shape {

    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    void calculateArea() {
        double area = 3.14 * radius * radius;
        System.out.println("Circle Area: " + area);
    }
}

class Rectangle extends Shape {

    double length, breadth;

    Rectangle(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    @Override
    void calculateArea() {
        double area = length * breadth;
        System.out.println("Rectangle Area: " + area);
    }
}

class Triangle extends Shape {

    double base, height;

    Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    @Override
    void calculateArea() {
        double area = 0.5 * base * height;
        System.out.println("Triangle Area: " + area);
    }
}

public class Mainhw2{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter circle radius: ");
        double radius = sc.nextDouble();

        System.out.print("Enter rectangle length: ");
        double length = sc.nextDouble();

        System.out.print("Enter rectangle breadth: ");
        double breadth = sc.nextDouble();

        System.out.print("Enter triangle base: ");
        double base = sc.nextDouble();

        System.out.print("Enter triangle height: ");
        double height = sc.nextDouble();

        Shape shape;

        shape = new Circle(radius);
        shape.calculateArea();

        shape = new Rectangle(length, breadth);
        shape.calculateArea();

        shape = new Triangle(base, height);
        shape.calculateArea();

        sc.close();
    }
}
