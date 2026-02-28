package teme.w04_oop1.ex3_point;

//just for manual testing of the Point class
class PointApp {
    public static void main(String[] args) {
        Point p1 = new Point(0, 0);
        Point p2 = new Point(3, 4);
        System.out.println(p1.distanceTo(p2));

        p1.move(5, 6);
        System.out.println(p1);

        System.out.println("x: " + p1.getX() + " y: " + p1.getY());
    }
}
