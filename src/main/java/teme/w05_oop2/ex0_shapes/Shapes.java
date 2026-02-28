package teme.w05_oop2.ex0_shapes;

import static java.lang.Math.sqrt;

class mShapes {
    public static void main(String[] args) {


        //after implementing Shape+Circle:
        Shape circle = new Circle(4);
        System.out.println("Circle: " + circle);
        System.out.println("Circle area: " + circle.area() + ", perimeter: " + circle.perimeter());

        //after implementing Rectangle:
        Shape rect = new Rectangle(6, 8);
        System.out.println("\nRectangle: " + rect);
        System.out.println("Rectangle area: " + rect.area() + ", perimeter: " + rect.perimeter());
        System.out.println("\nCircle larger than rectangle? " + circle.isLargerThan(rect));

        //after implementing Resizable:
        Resizable c2 = new Circle(3);
        System.out.println("\nBefore resize: " + c2);
        c2.resize(2);
        System.out.println("After x2 resize: " + c2);

        //after implementing WithPosition:
        Movable s1 = new Circle(1);
        s1.setCenter(new Point(4, 0));
        Movable s2 = new Circle(2);
        s2.move(4, 7);
        System.out.println("\nShapes: s1: " + s1 + ", s2: " + s2);
        System.out.println("Distance s1-s2: " + s1.distanceTo(s2));

        //after implementing Square:
        Square s3 = new Square(10);
        s3.resize(1.5);
        s3.move(2, 5);
        System.out.println("\nSquare: " + s3);

        //after implementing Ellipse:
        Ellipse e = new Ellipse(3, 5);
        e.move(2, 3);
        System.out.println("\nEllipse: " + e + "; area: " + e.area() + ", perimeter: " + e.perimeter() + ", center: " + e.getCenter());

        //after implementing growUntilBiggerThan():
        e.growUntilBiggerThan(70, 1.1);
        System.out.println("\nEllipse after grow until >= 70: area: " + e.area() + ", details: " + e);

    }
}


//================ POINT ================//
class Point {

    private final double x, y;

    Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    double getX() {
        return x;
    }

    double getY() {
        return y;
    }

    double distanceTo(Point other) {
        return sqrt(Math.pow(x - other.x, 2) + Math.pow(y - other.y, 2));
    }

    @Override
    public String toString() {
        return "Point{" + "x=" + x + ", y=" + y + '}';
    }
}


//================ SHAPES ================//

interface Shape {
    double area();

    double perimeter();

    default boolean isLargerThan(Shape other) {
        return this.area() > other.area();
    }
}

class Circle extends Movable implements Shape, Resizable {

    protected double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }

    @Override
    public double perimeter() {
        return 2 * Math.PI * radius;
    }

    @Override
    public String toString() {
        return "Circle{" +
                "radius=" + radius +
                '}';
    }

    @Override
    public void resize(double factor) {
        radius *= factor;
    }
}

class Rectangle extends Movable implements Shape, Resizable {
    private double L;
    private double l;

    Rectangle(double L, double l) {
        this.L = L;
        this.l = l;
    }

    @Override
    public double area() {
        return L * l;
    }

    @Override
    public double perimeter() {
        return 2 * (L + l);
    }

    @Override
    public String toString() {
        return "Rectangle{" +
                "L=" + L +
                ", l=" + l +
                '}';
    }

    @Override
    public void resize(double factor) {
        L *= factor;
        l *= factor;
    }
}

interface Resizable {
    void resize(double factor);
}

class Movable {
    protected Point center;

    Movable() {
        center = new Point(0, 0);
    }

    Point getCenter() {
        return center;
    }

    void setCenter(Point center) {
        this.center = center;
    }

    void move(double deltaX, double deltaY) {
        center = new Point(center.getX() + deltaX, center.getY() + deltaY);
    }

    double distanceTo(Movable other) {
        return center.distanceTo(other.center);
    }
}

class Square extends Movable implements Resizable, Shape {

    private double side;

    Square(double side) {
        this.side = side;
    }

    @Override
    public double area() {
        return side * side;
    }

    @Override
    public double perimeter() {
        return 4 * side;
    }

    @Override
    public void resize(double factor) {
        side *= factor;
    }

    @Override
    public String toString() {
        return "Square{" +
                "side=" + side +
                '}';
    }
}

class Ellipse extends Circle {

    private double radiusBig;

    Ellipse(double radiusBig, double radiusSmall) {
        super(radiusSmall);
        this.radiusBig = radiusBig;
    }

    @Override
    public double area() {
        //real area
        return Math.PI * radiusBig * radius;
    }

    @Override
    public double perimeter() {
        return Math.PI * (3 * (radius + radiusBig) - Math.sqrt((3 * radius + radiusBig) * (radius + 3 * radiusBig)));
    }

    @Override
    public String toString() {
        return super.toString();
    }

    @Override
    public void resize(double factor) {
        super.resize(factor);
    }

    void growUntilBiggerThan(double targetArea, double stepFactor) {
        while (area() < targetArea) {
            resize(stepFactor);
        }
    }
}
