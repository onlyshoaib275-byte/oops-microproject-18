
import java.util.Scanner;

// Class containing overloaded area() methods
class GeometryAreaCalculator {

    // Final constant
    static final double PI = 3.14159;

    // Area of Circle
    static double area(double radius) {
        System.out.println("\nCircle area() method is running.");
        return PI * radius * radius;
    }

    // Area of Rectangle
    static double area(double length, double breadth) {
        System.out.println("\nRectangle area() method is running.");
        return length * breadth;
    }

    // Area of Triangle
    static double area(double base, double height, String type) {
        System.out.println("\nTriangle area() method is running.");
        return 0.5 * base * height;
    }

    // Area of Square
    static double area(double side, String type) {
        System.out.println("\nSquare area() method is running.");
        return side * side;
    }
}

// Main Driver Class
public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("================================");
        System.out.println("     GEOMETRY AREA CALCULATOR");
        System.out.println("================================");

        // Circle
        System.out.print("\nEnter radius of circle: ");
        double radius = sc.nextDouble();

        // Rectangle
        System.out.print("Enter length of rectangle: ");
        double length = sc.nextDouble();

        System.out.print("Enter breadth of rectangle: ");
        double breadth = sc.nextDouble();

        // Triangle
        System.out.print("Enter base of triangle: ");
        double base = sc.nextDouble();

        System.out.print("Enter height of triangle: ");
        double height = sc.nextDouble();

        // Square
        System.out.print("Enter side of square: ");
        double side = sc.nextDouble();

        if (radius <= 0 || length <= 0 || breadth <= 0 ||
            base <= 0 || height <= 0 || side <= 0) {

            System.out.println("\nError: All values must be positive.");

        } else {

            System.out.println("\n========== RESULTS ==========");

            double circle = GeometryAreaCalculator.area(radius);
            System.out.println("Area of Circle = " + circle);

            double rectangle =
                GeometryAreaCalculator.area(length, breadth);
            System.out.println("Area of Rectangle = " + rectangle);

            double triangle =
                GeometryAreaCalculator.area(base, height, "triangle");
            System.out.println("Area of Triangle = " + triangle);

            double square =
                GeometryAreaCalculator.area(side, "square");
            System.out.println("Area of Square = " + square);

            System.out.println("\nPI Constant = " +
                               GeometryAreaCalculator.PI);
        }

        sc.close();
    }
}
