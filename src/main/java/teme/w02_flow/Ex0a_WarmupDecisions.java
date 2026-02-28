package teme.w02_flow;

class Ex0a_WarmupDecisions {

    static void whichIsBigger(int a, int b) {
        //TODO
        if (a > b) {
            System.out.println("First number is bigger");
        } else if (a < b) {
            System.out.println("Second number is bigger");
        } else {
            System.out.println("Numbers are equal");
        }

        //System.out.println("?");
    }

    static double max(double a, double b, double c) {
        //TODO

        if (a >= b && a >= c) {
            return a;
        } else if (b >= a && b >= c) {
            return b;
        } else return c;
    }

    static int dayOfWeek(String name) {
        //TODO
        String lowerNameCase = name.toLowerCase();
        switch (lowerNameCase) {
            case "luni":
                return 1;

            case "marti":
                return 2;

            case "miercuri":
                return 3;

            case "joi":
                return 4;

            case "vineri":
                return 5;

            case "sambata":
                return 6;

            case "duminica":
                return 7;

            default:
                return -1;

        }
    }

    public static void main(String[] args) {

        System.out.println("\nwhichIsBigger():");
        whichIsBigger(3, 1);
        whichIsBigger(1, 3);
        whichIsBigger(3, 3);

        System.out.println("\nmax(1,2,3)= " + max(1, 2, 3));
        System.out.println("max(3,2,1)= " + max(3, 2, 1));
        System.out.println("max(1,3,2)= " + max(1, 3, 2));
        System.out.println("max(3,3,1)= " + max(3, 3, 1));
        System.out.println("max(3,1,1)= " + max(3, 1, 1));
        System.out.println("max(1,3,1)= " + max(1, 3, 1));

        System.out.println("\ndayOfWeek('luni') = " + dayOfWeek("luni"));
        System.out.println("dayOfWeek('DUMINICA') = " + dayOfWeek("DUMINICA"));
        System.out.println("dayOfWeek('ViNeRi') = " + dayOfWeek("ViNeRi"));
        System.out.println("dayOfWeek('invalid') = " + dayOfWeek("invalid"));
    }
}
