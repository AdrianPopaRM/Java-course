package teme.w02_flow;

class Ex10_ConsecutiveRepeats {

    static String onlyConsecutiveRepeating(int[] numbersArray) {

        //TODO: your code here

        String newArr = "";
        int x = 0;
        int j = 0;

        //pt verificarea valorilor duble consecutive
        for (int i = 1; i <= numbersArray.length - 1; i++) {

            if (numbersArray[numbersArray.length - 1] == numbersArray[numbersArray.length - 2]
                    && i == numbersArray.length - 1) {
                return newArr += numbersArray[numbersArray.length - 1];
            }
            j = i + 1;
            if (numbersArray[i - 1] == numbersArray[i]) {
                x = numbersArray[i - 1];
                newArr += x + " ";
                while (j <= numbersArray.length - 1 && x == numbersArray[j]) {
                    j++;
                    i++;
                }

            }

        }

        return newArr;
    }


    public static void main(String[] args) {
        System.out.println(onlyConsecutiveRepeating(new int[]{}));                          //expected: ''
        System.out.println(onlyConsecutiveRepeating(new int[]{1, 1}));                      //expected: '1'
        System.out.println(onlyConsecutiveRepeating(new int[]{1, 1, 1}));                   //expected: '1'
        System.out.println(onlyConsecutiveRepeating(new int[]{1, 1, 2, 1, 1}));             //expected: '1 1'
        System.out.println(onlyConsecutiveRepeating(new int[]{1, 4, 3, 4}));                //expected: ''
        System.out.println(onlyConsecutiveRepeating(new int[]{1, 4, 4, 4, 3, 5, 5, 4, 4})); //expected: '4 5 4'
        System.out.println(onlyConsecutiveRepeating(new int[]{1, 4, 4, 4, 4, 4, 5, 7, 8, 7, 2, 2, 9, 9, 9})); //expected: '4 2 9'
    }
}
