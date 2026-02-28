package teme.w04_oop1.ex3_point;

import static java.lang.StrictMath.pow;
import static java.lang.StrictMath.sqrt;

public class Point {
    private double x;
    private double y;

    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public String toString() {
        return "value of x: " + x + ", value of y: " + y;
    }

    public double distanceTo(Point other) {
        double deltaX = other.getX() - this.x;
        double deltaY = other.getY() - this.y;
        return sqrt(pow(deltaX, 2) + pow(deltaY, 2));
    }

    public void move(double deltaX, double deltaY) {
        this.x += deltaX;
        this.y += deltaY;
    }

    public static boolean canFormTriangle(Point p1, Point p2, Point p3) {
        double side12 = p1.distanceTo(p2);
        double side23 = p2.distanceTo(p3);
        double side13 = p1.distanceTo(p3);

        boolean firstEdge = (side12 + side23) > side13;
        boolean secondEdge = (side12 + side13) > side23;
        boolean thirdEdge = (side23 + side13) > side12;

        return firstEdge && secondEdge && thirdEdge;
    }

    public static boolean canFormRightAngledTriangle(Point p1, Point p2, Point p3) {
        double side12 = p1.distanceTo(p2);
        double side23 = p2.distanceTo(p3);
        double side13 = p1.distanceTo(p3);

        boolean firstP = (pow(side12, 2) + pow(side23, 2)) == pow(side13, 2);
        boolean secondP = (pow(side12, 2) + pow(side13, 2)) == pow(side23, 2);
        boolean thridP = (pow(side23, 2) + pow(side13, 2)) == pow(side12, 2);

        return canFormTriangle(p1, p2, p3) && (firstP || secondP || thridP);
    }

}
