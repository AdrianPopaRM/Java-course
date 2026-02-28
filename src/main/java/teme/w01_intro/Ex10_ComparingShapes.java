package teme.w01_intro;

class Ex10_ComparingShapes {

    static final double PI = 3.141592; //approximate value of PI constant from math, can be used in your computation


    static double circleArea(double radius) {
        //todo: your code here!
        double area;
        return area = radius > 0 ? (PI * radius * radius) : -1;
    }

    static double circleLength(double radius) {
        //todo: your code here!
        double length;
        return length = radius > 0 ? (2 * PI * radius) : -1;
    }


    static double squareArea(double side) {
        //todo: your code here!
        double area;
        return area = side > 0 ? (side * side) : -1;
    }

    static double squarePerimeter(double side) {
        //todo: your code here!
        double perimeter;
        return perimeter = side > 0 ? (4 * side) : -1;
    }


    /**
     * Computes and compares the AREAS of 2 different shapes
     *
     * @param radius radius of the circle shape
     * @param side   side of the square shape
     * @return "square" if the square shape has the bigger area, or "circle" otherwise
     */
    static String whichHasGreaterArea(double radius, double side) {
        //todo: your code here!
        double areaC = circleArea(radius);
        double areaS = squareArea(side);
        String compareValue = areaC > areaS ? "circle" : "square";
        return compareValue;
    }

    /**
     * Computes and compares the PERIMETERS of 2 different shapes
     *
     * @param radius radius of the circle shape
     * @param side   side of the square shape
     * @return "square" if the square shape has the bigger perimeter, or "circle" otherwise
     */
    static String whichHasGreaterPerimeter(double radius, double side) {
        //todo: your code here!
        double lengthC = circleLength(radius);
        double perimeterS = squarePerimeter(side);
        String compareValue = lengthC > perimeterS ? "circle" : "square";
        return compareValue;
    }

    //--- MAIN, just for manual tests ---//
    public static void main(String[] args) {
        System.out.println("Area of circle with r=5: " + circleArea(5));
        System.out.println("Length of circle with r=5: " + circleLength(5));

        System.out.println("Area of square with side=8: " + squareArea(8));
        System.out.println("Perimeter of square with side=8: " + squarePerimeter(8));

        System.out.println("circle(r=5) vs square(l=8) - has greater AREA: '" + whichHasGreaterArea(5, 8) + "'");
        System.out.println("circle(r=5) vs square(l=8) - has greater PERIMETER: '" + whichHasGreaterPerimeter(5, 8) + "'");
    }
}
