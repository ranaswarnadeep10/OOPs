import java.util.*;

// Shape interface with getArea() method
interface Shape {
    double getArea(); // Method to be implemented by all shapes
}

// Rectangle class implementing Shape interface
class Rectangle implements Shape {
    private double length;
    private double width;

    // Constructor
    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    // Implementing getArea() for Rectangle
    public double getArea() {
        return length * width;
    }
}

// Circle class implementing Shape interface
class Circle implements Shape {
    private double radius;

    // Constructor
    public Circle(double radius) {
        this.radius = radius;
    }

    // Implementing getArea() for Circle
    public double getArea() {
        return Math.PI * radius * radius;
    }
}

// Triangle class implementing Shape interface
class Triangle implements Shape {
    private double base;
    private double height;

    // Constructor
    public Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    // Implementing getArea() for Triangle
    public double getArea() {
        return 0.5 * base * height;
    }
}

// Main class
public class ShapeAreaCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Shape Area Calculator ===");
        System.out.println("1. Rectangle");
        System.out.println("2. Circle");
        System.out.println("3. Triangle");
        System.out.print("Enter your choice (1-3): ");
        int choice = sc.nextInt();

        Shape shape = null; // Reference to Shape interface

        switch (choice) {
            case 1:
                System.out.print("Enter length of Rectangle: ");
                double length = sc.nextDouble();
                System.out.print("Enter width of Rectangle: ");
                double width = sc.nextDouble();
                shape = new Rectangle(length, width);
                break;

            case 2:
                System.out.print("Enter radius of Circle: ");
                double radius = sc.nextDouble();
                shape = new Circle(radius);
                break;

            case 3:
                System.out.print("Enter base of Triangle: ");
                double base = sc.nextDouble();
                System.out.print("Enter height of Triangle: ");
                double height = sc.nextDouble();
                shape = new Triangle(base, height);
                break;

            default:
                System.out.println("Invalid choice!");
                System.exit(0);
        }

        // Display the area
        System.out.println("\nThe area of the selected shape is: " + shape.getArea());

        sc.close();
    }
}
