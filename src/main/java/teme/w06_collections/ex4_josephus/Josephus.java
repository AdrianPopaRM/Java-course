package teme.w06_collections.ex4_josephus;

import java.util.ArrayList;
import java.util.List;

class Josephus {

    /**
     * @return the number of the last remaining soldier
     */
    static int eliminate(int total, int step) {
        System.out.println("\nTotal soldiers: " + total + ", will eliminate them with step: " + step);

        int remaining = 1;
        if (total == 1) {
            System.out.println("Last standing: " + remaining);
            return remaining;
        }

        List<Integer> remainingPersons = new ArrayList<>();
        List<Integer> copyRemainingPers = new ArrayList<>();
//        List<Integer> eliminatedPersons = new ArrayList<>();

        int j = 1;
        for (int i = 0; i < total; i++) {
            if (j <= total) {
                remainingPersons.add(i, j);
                copyRemainingPers.add(i, j);
                j++;
            }
        }

        if (step == 1) {
            remaining = remainingPersons.get(total - 1);
            System.out.println("Last standing: " + remaining);
            return remaining;
        }

        while (copyRemainingPers.size() != 1) {
            for (int i = step - 1; i < remainingPersons.size(); i += step) {
                if (!remainingPersons.get(i).equals(0)) {
//                    eliminatedPersons.add(remainingPersons.get(i));
                    copyRemainingPers.remove(remainingPersons.get(i));
                    remainingPersons.set(i, 0);
                }
            }
            remainingPersons.addAll(copyRemainingPers);
        }

        remaining = copyRemainingPers.get(0);

//        System.out.println("remaining persons: " + remainingPersons);
//        System.out.println("eliminated persons: " + eliminatedPersons);
//        System.out.println("Copy remaining persons: " + copyRemainingPers);
        System.out.println("Last standing: " + remaining);
        return remaining;
    }


    /**
     * Some manual tests
     */
    public static void main(String[] args) {
        System.out.println(eliminate(1, 1));  //prints: 1
        System.out.println(eliminate(3, 1));  //3
        System.out.println(eliminate(3, 3));  //2
        System.out.println(eliminate(5, 2));  //3
        System.out.println(eliminate(5, 3));  //4
        System.out.println(eliminate(5, 7));  //4
        System.out.println(eliminate(10, 3)); //4
    }
}