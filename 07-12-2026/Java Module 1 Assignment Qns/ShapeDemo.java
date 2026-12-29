import java.util.Scanner;

class Shape {
    double area() {
        return 0;
    }
}

class Circle extends Shape {
    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    double area() {
        return Math.PI * radius * radius;
    }
}

class Rectangle extends Shape {
    double length, breadth;

    Rectangle(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    double area() {
        return length * breadth;
    }
}

class Triangle extends Shape {
    double base, height;

    Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    double area() {
        return 0.5 * base * height;
    }
}

public class ShapeDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter radius of circle: ");
        double r = sc.nextDouble();

        System.out.print("Enter length and breadth of rectangle: ");
        double l = sc.nextDouble();
        double b = sc.nextDouble();

        System.out.print("Enter base and height of triangle: ");
        double base = sc.nextDouble();
        double h = sc.nextDouble();

        Circle c = new Circle(r);
        Rectangle rect = new Rectangle(l, b);
        Triangle t = new Triangle(base, h);

        System.out.printf("Area of Circle: %.2f%n", c.area());
        System.out.printf("Area of Rectangle: %.2f%n", rect.area());
        System.out.printf("Area of Triangle: %.2f%n", t.area());

        sc.close();
    }
}