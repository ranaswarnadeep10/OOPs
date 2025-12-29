import java.util.*;

// Drawable interface
interface Drawable {
    void draw();  // Abstract method to be implemented by shapes
}

// Circle class implementing Drawable
class Circle implements Drawable {
    public void draw() {
        System.out.println("\nDrawing a Circle:");
        System.out.println("    ***    ");
        System.out.println(" *       * ");
        System.out.println("*         *");
        System.out.println(" *       * ");
        System.out.println("    ***    ");
    }
}

// Rectangle class implementing Drawable
class Rectangle implements Drawable {
    public void draw() {
        System.out.println("\nDrawing a Rectangle:");
        System.out.println("**************");
        System.out.println("*            *");
        System.out.println("*            *");
        System.out.println("**************");
    }
}

// Triangle class implementing Drawable
class Triangle implements Drawable {
    public void draw() {
        System.out.println("\nDrawing a Triangle:");
        System.out.println("     *     ");
        System.out.println("    * *    ");
        System.out.println("   *   *   ");
        System.out.println("  *     *  ");
        System.out.println(" ********* ");
    }
}

// Main class
public class DrawableShapes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Drawable shape = null;

        System.out.println("=== Drawable Shape Program ===");
        System.out.println("1. Circle");
        System.out.println("2. Rectangle");
        System.out.println("3. Triangle");
        System.out.print("Enter your choice (1-3): ");
        int choice = sc.nextInt();

        // Create appropriate shape object based on user choice
        switch (choice) {
            case 1 -> shape = new Circle();
            case 2 -> shape = new Rectangle();
            case 3 -> shape = new Triangle();
            default -> {
                System.out.println("Invalid choice!");
                System.exit(0);
            }
        }

        // Polymorphic call
        shape.draw();

        sc.close();
    }
}
