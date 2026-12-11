import java.util.Arrays;
import java.util.Comparator;

public class ShapeHierarchyDemo {
    static abstract class Shape {
        abstract double area();
        abstract double perimeter();
        public int compareArea(Shape other) { return Double.compare(area(), other.area()); }
        public int compareArea(double numericArea) { return Double.compare(area(), numericArea); }
    }
    static class Circle extends Shape {
        private final double radius;
        private final String color;
        Circle(double radius) { this(radius, "unspecified"); }
        Circle(double radius, String color) { this.radius = radius; this.color = color; }
        @Override double area() { return Math.PI * radius * radius; }
        @Override double perimeter() { return 2 * Math.PI * radius; }
        @Override public String toString() { return "Circle (" + color + ")"; }
    }
    static class Rectangle extends Shape {
        private final double width, height;
        Rectangle(double side) { this(side, side); }
        Rectangle(double width, double height) { this.width = width; this.height = height; }
        @Override double area() { return width * height; }
        @Override double perimeter() { return 2 * (width + height); }
        @Override public String toString() { return "Rectangle"; }
    }
    static class Triangle extends Shape {
        private final double a, b, c;
        Triangle(double legA, double legB) { this(legA, legB, Math.hypot(legA, legB)); }
        Triangle(double a, double b, double c) {
            if (a + b <= c || a + c <= b || b + c <= a)
                throw new IllegalArgumentException("These sides do not form a triangle.");
            this.a = a; this.b = b; this.c = c;
        }
        @Override double area() {
            double s = (a + b + c) / 2;
            return Math.sqrt(s * (s - a) * (s - b) * (s - c));
        }
        @Override double perimeter() { return a + b + c; }
        @Override public String toString() { return "Triangle"; }
    }
    public static void main(String[] args) {
        Shape[] shapes = { new Circle(3, "blue"), new Rectangle(4, 6),
                           new Triangle(3, 4), new Rectangle(5) };
        System.out.println("Shapes by descending area:");
        Arrays.sort(shapes, Comparator.comparingDouble(Shape::area).reversed());
        for (Shape shape : shapes)
            System.out.printf("%s: area %.2f, perimeter %.2f%n",
                    shape, shape.area(), shape.perimeter());
        System.out.println("Largest compared with area 20: "
                + shapes[0].compareArea(20.0));
        System.out.println("Largest compared with next shape: "
                + shapes[0].compareArea(shapes[1]));
    }
}