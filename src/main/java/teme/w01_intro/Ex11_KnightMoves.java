package teme.w01_intro;

class Ex11_KnightMoves {

    /**
     * Check if a given position is valid (within the bounds of a 8x8 chess table)
     *
     * @param row row number (valid range: 1..8)
     * @param col column number (valid range: 1..8)
     * @return true if both row and col values are in valid range, false otherwise
     */
    static boolean isValidPos(int row, int col) {
        //TODO: your code here!
        //boolean validRow = 1 <= row && row <= 8;
        boolean validateRow = 1 <= row ? (row <= 8 ? true : false) : false;
        boolean validateCol = 1 <= col ? (col <= 8 ? true : false) : false;
        return validateRow && validateCol;
    }

    /**
     * Starting from a current position (row+column) and a given piece movement on table
     * (specified as a number of rows to move, and a number of columns, relative to current pos)
     * it will compute and return the destination position, encoded as a single String value.
     * <p>
     * If either the current or the destination position are invalid (outside the table)
     * it will return instead just an empty string.
     *
     * @param crtRow     current row (valid range: 1..8)
     * @param crtCol     current column (valid range: 1..8)
     * @param rowsToMove number of rows to move (a positive or negative number)
     * @param colsToMove number of rows to move (a positive or negative number)
     * @return the destination position as a string with format "(row,col)",
     * or empty string if source or destination positions are invalid
     */
    static String getDestinationIfValid(int crtRow, int crtCol,
                                        int rowsToMove, int colsToMove) {
        //TODO: your code here!
        //hint: may call here isValidPos() as needed..

        boolean isValidSource = isValidPos(crtRow, crtCol);

        int newRow = crtRow + rowsToMove;
        int newCol = crtCol + colsToMove;

        boolean isValidDestination = isValidPos(newRow, newCol);

        String destination = "(" + newRow + "," + newCol + ")";
        return isValidSource && isValidDestination ? destination : "";
    }

    /**
     * Given the current position of a knight (row+column), it will compute and return
     * the list of all VALID possible destinations to reach in 1 valid knight move.
     *
     * @param crtRow current row
     * @param crtCol current column
     * @return list of all valid destinations, in format "(row1,col1)(row2,col2)...(rowN,colN)"
     * (the order of destination cells doesn't count)
     */

    static String possibleDestinations(int xRow, int yCol) {

        /*am adaugat o alta functie pentru a-mi afisa toate posibilele mutari, pentru a o
        putea folosi intr-o functie ternara*/

        String validDestination1 = isValidPos(xRow + 1, yCol + 2) ?
                "(" + (xRow + 1) + "," + (yCol + 2) + ")" : "";

        String validDestination2 = isValidPos(xRow + 1, yCol - 2) ?
                "(" + (xRow + 1) + "," + (yCol - 2) + ")" : "";

        String validDestination3 = isValidPos(xRow - 1, yCol + 2) ?
                "(" + (xRow - 1) + "," + (yCol + 2) + ")" : "";

        String validDestination4 = isValidPos(xRow - 1, yCol - 2) ?
                "(" + (xRow - 1) + "," + (yCol - 2) + ")" : "";

        String validDestination5 = isValidPos(xRow + 2, yCol + 1) ?
                "(" + (xRow + 2) + "," + (yCol + 1) + ")" : "";

        String validDestination6 = isValidPos(xRow + 2, yCol - 1) ?
                "(" + (xRow + 2) + "," + (yCol - 1) + ")" : "";

        String validDestination7 = isValidPos(xRow - 2, yCol + 1) ?
                "(" + (xRow - 2) + "," + (yCol + 1) + ")" : "";

        String validDestination8 = isValidPos(xRow - 2, yCol - 1) ?
                "(" + (xRow - 2) + "," + (yCol - 1) + ")" : "";

        String allValidDestinations = validDestination1 + validDestination2 + validDestination3
                + validDestination4 + validDestination5 + validDestination6 + validDestination7 + validDestination8;
        return allValidDestinations;
    }

    static String getAllValidDestinations(int crtRow, int crtCol) {
        //TODO: your code here!

        String validPosition = isValidPos(crtRow, crtCol) ? possibleDestinations(crtRow, crtCol) : "";

        return validPosition;

        /*if (!isValidPos(crtRow, crtCol)) {
            return allValidDestinations;
        }

        if (isValidPos(crtRow + 1, crtCol + 2)) {
            allValidDestinations += "(" + (crtRow + 1) + "," + (crtCol + 2) + ")";
        }

        if (isValidPos(crtRow + 1, crtCol - 2)) {
            allValidDestinations += "(" + (crtRow + 1) + "," + (crtCol - 2) + ")";
        }

        if (isValidPos(crtRow - 1, crtCol + 2)) {
            allValidDestinations += "(" + (crtRow - 1) + "," + (crtCol + 2) + ")";
        }

        if (isValidPos(crtRow - 1, crtCol - 2)) {
            allValidDestinations += "(" + (crtRow - 1) + "," + (crtCol - 2) + ")";
        }

        if (isValidPos(crtRow + 2, crtCol + 1)) {
            allValidDestinations += "(" + (crtRow + 2) + "," + (crtCol + 1) + ")";
        }

        if (isValidPos(crtRow + 2, crtCol - 1)) {
            allValidDestinations += "(" + (crtRow + 2) + "," + (crtCol - 1) + ")";
        }

        if (isValidPos(crtRow - 2, crtCol + 1)) {
            allValidDestinations += "(" + (crtRow - 2) + "," + (crtCol + 1) + ")";
        }

        if (isValidPos(crtRow - 2, crtCol - 1)) {
            allValidDestinations += "(" + (crtRow - 2) + "," + (crtCol - 1) + ")";
        }

        return allValidDestinations;*/
    }

    /**
     * Main, just for running manual tests
     */
    public static void main(String[] args) {
        System.out.println(isValidPos(1, 9));
        System.out.println(isValidPos(2, 4));

        System.out.println(getDestinationIfValid(1, 1, -2, +1));
        System.out.println(getDestinationIfValid(1, 1, +2, +1));

        System.out.println(getAllValidDestinations(1, 1));
        System.out.println(getAllValidDestinations(2, 4));
    }
}
