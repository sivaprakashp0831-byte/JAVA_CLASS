class AreaCalculator {
    public double Area(double radius) {
        return Math.PI * radius * radius;
    }

    public double Area(double length, double width) {
        return length * width;
    }

    public float Area(float side) {
        return side * side;
    }
}

public class Main {
    public static void main(String[] args) {
        AreaCalculator calculator = new AreaCalculator();

        double radius = 5.0;
        double length = 10.0;
        double width = 4.0;
        double side = 6.0;

        System.out.println("Area of Circle: " + calculator.Area(5.0));
        System.out.println("Area of Rectangle: " + calculator.Area(10.0, 4.0));
        System.out.println("Area of Square: " + calculator.Area(6.0f));
    }
}

