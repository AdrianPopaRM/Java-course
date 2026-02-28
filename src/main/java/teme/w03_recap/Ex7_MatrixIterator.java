package teme.w03_recap;

import java.util.Arrays;

class Ex7_MatrixIterator {

    static int sumAll(int[][] matrix) {
        int sum = 0;
        //System.out.println(matrix.length);
        for (int[] row : matrix) {
            for (int number : row) {
                sum += number;
            }
        }
        return sum;
    }

    static int sumDiag1(int[][] matrix) {
        int sum = 0;
        if (matrix.length == 0) {
            return 0;
        }
        if (matrix.length == 1) {
            return matrix[0][0];
        }

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix.length; j++) {
                if (i == j) {
                    sum += matrix[i][j];
                }
            }
        }
        return sum;
    }

    static int[] elementsDiag2(int[][] matrix) {
        int[] sum = new int[matrix.length];
        if (matrix.length == 0) {
            return sum;
        }
        if (matrix.length == 1) {
            return matrix[0];
        }

        int col = matrix.length - 1;
        int row = 0;
        while (col >= 0 && row < matrix.length) {
            sum[row] = matrix[row][col];
            col--;
            row++;
        }
        return sum;
    }

    static int sumPerimeter(int[][] matrix) {
        int sum = 0;
        int length = matrix.length;

        if (length == 0) {
            return 0;
        }
        if (length == 1) {
            return matrix[0][0];
        }
        if (length == 2) {
            return sumAll(matrix);
        }

        for (int row = 0; row < length; row++) {
            for (int col = 0; col < length; col++) {
                if (row == 0) {
                    sum += matrix[row][col];
                }
                if (row == length - 1) {
                    sum += matrix[row][col];
                }
                if (row > 0 && row < length - 1) {
                    sum += matrix[row][0] + matrix[row][length - 1];
                    break;
                }

            }
        }

        return sum;
    }


    //Helper function, jus for displaying the matrix
    private static void display(int[][] matrix) {
        String s = "";
        for (int[] row : matrix) {
            for (int elem : row) {
                s += elem + " ";
            }
            s += "\n";
        }
        System.out.println("\nThe matrix:\n" + s);
    }

    /**
     * Some manual tests:
     */
    public static void main(String[] args) {
        printInfo(new int[][]{});

        printInfo(new int[][]{
                {1}});

        printInfo(new int[][]{
                {1, 2},
                {3, 4}});

        printInfo(new int[][]{
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}});

        printInfo(new int[][]{
                {1, 1, 1, 1},
                {1, 2, 3, 1},
                {1, 4, 5, 1},
                {1, 1, 1, 1}});

        printInfo(new int[][]{
                {1, 2, 3, 4},
                {5, 6, 7, 8},
                {9, 10, 11, 12},
                {13, 14, 15, 16}});
    }

    private static void printInfo(int[][] m) {
        display(m);
        System.out.println("sumAll: " + sumAll(m));
        System.out.println("sumDiag1: " + sumDiag1(m));
        System.out.println("elementsDiag2: " + Arrays.toString(elementsDiag2(m)));
        System.out.println("sumPerimeter: " + sumPerimeter(m));
    }
}
