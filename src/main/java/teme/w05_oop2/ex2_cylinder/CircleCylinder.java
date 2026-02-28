package teme.w05_oop2.ex2_cylinder;

class CircleCylinder {

    public static void main(String[] args) {

        Circle base = new Circle(0.1, 0.2, 2.5);
        System.out.println("base: " + base);
        System.out.println("base area: " + base.area() + ", length: " + base.length());


        //with inheritance:
        CylinderH ch = new CylinderH(0.1, 0.2, 2.5, 3.5);
        System.out.println("\nch: " + ch);
        System.out.println("ch: base: " + ch.getBase());
        System.out.println("ch: base area: " + ch.getBase().area());
        System.out.println("ch: total area: " + ch.area() + ", volume: " + ch.volume());
        //this will work, even if length() doesn't make too much sense for a cylinder, but is inherited anyway from Circle
        System.out.println("ch length?: " + ch.length());
        System.out.println();

        //with composition:
        CylinderC cc = new CylinderC(0.1, 0.2, 2.5, 3.5);
        System.out.println("\ncc: " + cc);
        System.out.println("cc: base: " + cc.getBase());
        System.out.println("cc: base area: " + cc.getBase().area());
        System.out.println("cc: total area: " + cc.area() + ", volume: " + cc.volume());
        //this should not work, will result in compile error (as length has no meaning for a cylinder, you should not implement it)
        //System.out.println("cc length?: " + cc.length());


        System.out.println();
        CylinderH c1 = new CylinderH(1, 1, 2, 4);
        System.out.println(c1);
        System.out.println("vol: " + c1.volume());
        System.out.println("area: " + c1.area());
        System.out.println("base: " + c1.getBase());
        System.out.println(c1.getBase().getRadius());
    }
}

class Circle {
    private double centerX;
    private double centerY;
    private double radius;

    Circle(double centerX, double centerY, double radius) {
        this.centerX = centerX;
        this.centerY = centerY;
        this.radius = radius;
    }

    public double getCenterX() {
        return centerX;
    }

    public double getCenterY() {
        return centerY;
    }

    public double getRadius() {
        return radius;
    }

    public double area() {
        return Math.PI * radius * radius;
    }

    public double length() {
        return 2 * Math.PI * radius;
    }

    @Override
    public String toString() {
        return "Circle{" +
                "centerX=" + centerX +
                ", centerY=" + centerY +
                ", radius=" + radius +
                '}';
    }
}

class CylinderH extends Circle implements Cylinder {
    private double height;

    CylinderH(double centerX, double centerY, double radius, double height) {
        super(centerX, centerY, radius);
        this.height = height;
    }

    CylinderH(Circle circle, double height) {
        super(circle.getCenterX(), circle.getCenterY(), circle.getRadius());
        this.height = height;
    }

    public double getHeight() {
        return this.height;
    }

    public Circle getBase() {
        return new Circle(getCenterX(), getCenterY(), getRadius());
    }

    @Override
    public double volume() {
        return super.area() * height;
    }

    @Override
    public double area() {
        return 2 * super.area() + height * super.length();
    }

    @Override
    public String toString() {

        return "CylinderH{centerX=" + super.getCenterX() + ", centerY=" + super.getCenterY() +
                ", radius=" + super.getRadius() +
                ", height=" + height +
                '}';
    }
}

class CylinderC implements Cylinder {
    private Circle base;
    private double height;

    public CylinderC(double x, double y, double r, double height) {
        this.base = new Circle(x, y, r);
        this.height = height;
    }

    public CylinderC(Circle base, double height) {
        this.height = height;
        this.base = new Circle(base.getCenterX(), base.getCenterY(), base.getRadius());
    }

    public Circle getBase() {
        return base;
    }

    public double getHeight() {
        return this.height;
    }

//    public double volume() {
//        return base.area() * height;
//    }
//
//    public double area() {
//        return 2 * base.area() + height * base.length();
//    }

    @Override
    public String toString() {

        return "CylinderH{centerX=" + base.getCenterX() + ", centerY=" + base.getCenterY() +
                ", radius=" + base.getRadius() +
                ", height=" + height +
                '}';
    }

}

interface Cylinder {

    default double volume() {
        return getBase().area() * getHeight();
    }

    default double area() {
        return 2 * getBase().area() + getHeight() * getBase().length();
    }

    double getHeight();

    Circle getBase();

}