package teme.w01_intro;

class Ex1b_CheckTriangleBySides {

    //========== THE 2 METHODS YOU NEED TO COMPLETE/FIX! ==========//
    //You should:
    // - complete missing code/fix these methods...
    // - ...then run tests from Ex1b_Tests class
    // - repeat until all tests pass successfully :)
    //=============================================================//

    /**
     * Method which computes if 3 given LENGTH values can be the sides of a valid triangle
     *
     * @return true if they can form a triangle, false otherwise
     */
    static boolean canFormValidTriangle(int s1, int s2, int s3) {

        //TODO: write your logic here, so it returns true/false as needed

        boolean firstEdge = (s1 + s2) > s3;
        boolean secondEdge = (s1 + s3) > s2;
        boolean thirdEdge = (s2 + s3) > s1;
        return firstEdge && secondEdge && thirdEdge;
        //<--- REPLACE THIS WITH YOUR CODE!
    }

    /**
     * Method which computes if 3 given LENGTH values:
     * - can be the sides of a valid triangle
     * - AND that triangle is also right-angled
     *
     * @return true if they can form a right-angled triangle, false otherwise
     */
    static boolean canFormValidRightAngledTriangle(int s1, int s2, int s3) {

        //TODO: write your logic here, so it returns true/false as needed
        //HINT: you may also reuse/call here the method 'canFormValidTriangle' (if you fixed that one) to first check the triangle is valid..

        boolean firstP = (s1 * s1 + s2 * s2) == s3 * s3;
        boolean secondP = (s1 * s1 + s3 * s3) == s2 * s2;
        boolean thridP = (s2 * s2 + s3 * s3) == s1 * s1;
        return canFormValidTriangle(s1, s2, s3) && (firstP || secondP || thridP); //<--- REPLACE THIS WITH YOUR CODE!
    }

    //========== METHOD FOR MANUAL TESTING ==========//

    /**
     * MAIN method, you can use it to easily run some manual tests (before running all automatic tests from separate test class)
     */
    public static void main(String[] args) {
        testIt(1, 2, 4);
        testIt(4, 1, 3);
        testIt(1, 2, 2);
        testIt(3, 4, 5);
        testIt(-1, -2, -2);
        testIt(0, 0, 0);
    }

    //helper method, for manual tests
    private static void testIt(int s1, int s2, int s3) {
        System.out.println("\nSides (" + s1 + "," + s2 + "," + s3 + ") -> " +
                "valid triangle? : " + canFormValidTriangle(s1, s2, s3));
        System.out.println("Sides (" + s1 + "," + s2 + "," + s3 + ") -> " +
                "right-angle triangle? : " + canFormValidRightAngledTriangle(s1, s2, s3));
    }
}
