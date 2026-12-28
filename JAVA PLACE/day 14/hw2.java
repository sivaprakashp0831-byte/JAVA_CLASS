
import java.util.Scanner;

class Vehicle {
    String brand;
    int speed;

    Vehicle(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
    }

    void displayDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Speed: " + speed);
    }
}

class Car extends Vehicle {
    int numberOfDoors;

    Car(String brand, int speed, int numberOfDoors) {
        super(brand, speed);
        this.numberOfDoors = numberOfDoors;
    }

    @Override
    void displayDetails() {
        System.out.println("Car Details:");
        super.displayDetails();
        System.out.println("Number of Doors: " + numberOfDoors);
    }
}

class Bike extends Vehicle {
    String bikeType;

    Bike(String brand, int speed, String bikeType) {
        super(brand, speed);
        this.bikeType = bikeType;
    }

    @Override
    void displayDetails() {
        System.out.println("Bike Details:");
        super.displayDetails();
        System.out.println("Bike Type: " + bikeType);
    }
}

public class hw2{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Car Details");

        System.out.print("Enter Brand: ");
        String carBrand = sc.nextLine();

        System.out.print("Enter Speed: ");
        int carSpeed = sc.nextInt();

        System.out.print("Enter Number of Doors: ");
        int doors = sc.nextInt();

        sc.nextLine();

        System.out.println("\nEnter Bike Details");

        System.out.print("Enter Brand: ");
        String bikeBrand = sc.nextLine();

        System.out.print("Enter Speed: ");
        int bikeSpeed = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter Bike Type: ");
        String bikeType = sc.nextLine();

        Car c = new Car(carBrand, carSpeed, doors);
        Bike b = new Bike(bikeBrand, bikeSpeed, bikeType);

        System.out.println();

        c.displayDetails();

        System.out.println();

        b.displayDetails();
    }
}