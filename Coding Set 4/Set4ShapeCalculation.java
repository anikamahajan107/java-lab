public class Set4ShapeCalculation {
    interface Drawable { void draw(); }
    static abstract class Shape {
        public abstract double calculateArea();
        public void display() { System.out.printf("Area: %.2f%n", calculateArea()); }
    }
    static class Circle extends Shape implements Drawable {
        private final double radius;
        Circle(double radius) { this.radius = radius; }
        @Override public double calculateArea() { return Math.PI * radius * radius; }
        @Override public void draw() { System.out.println("Drawing a circle."); }
    }
    static class Rectangle extends Shape implements Drawable {
        private final double width, height;
        Rectangle(double width, double height) { this.width = width; this.height = height; }
        @Override public double calculateArea() { return width * height; }
        @Override public void draw() { System.out.println("Drawing a rectangle."); }
    }
    public static void main(String[] args) {
        Shape[] shapes = { new Circle(3), new Rectangle(4, 5) };
        for (Shape shape : shapes) {
            shape.display();
            ((Drawable) shape).draw();
        }
    }
}