package teme.w05_oop2.ex4_list;

import java.util.Arrays;

/**
 * Custom class, which stores a sequence of elements, of type String,
 * using an array of String values.
 */
class MyArrayList implements MyList {
    private int counterValues;
    public String[] arrayList = {};


    /**
     * Get the size of the list (number of elements it contains)
     */
    public int size() {
        return counterValues;
    }

    /**
     * Return the element at the specified index
     * (or null if index is invalid)
     */
    public String get(int index) {
        if (index > -1 && index < counterValues) {
            return arrayList[index];
        }
        return null;
    }

    /**
     * Update the element at a specified index
     * (does nothing if index is invalid)
     */
    public void set(int index, String newValue) {
        if (index >= 0 && index < counterValues) {
            arrayList[index] = newValue;
        }
    }

    /**
     * Insert a new value at the given position in the list,
     * shifting all elements after it with one position up.
     * If index equals size, it means append to list.
     * (does nothing if index is invalid)
     */
    public void insert(int index, String newValue) {
        if (index == counterValues) {
            arrayList = Arrays.copyOf(arrayList, counterValues + 1);
            arrayList[index] = newValue;
            counterValues++;
        } else if (index == 0 && counterValues > 0) {
            String[] leftList = new String[1];
            leftList[index] = newValue;
            String[] rightList = Arrays.copyOf(arrayList, counterValues);
            arrayList = Arrays.copyOf(leftList, counterValues + 1);
            counterValues++;
            int j = 1;
            for (int i = 0; i < rightList.length; i++) {
                arrayList[j] = rightList[i];
                j++;
            }
        } else if (index <= counterValues && index > 0) {
            String[] leftList = Arrays.copyOfRange(arrayList, 0, index);
            leftList = Arrays.copyOf(leftList, leftList.length + 1);
            leftList[index] = newValue;
            String[] rightList = Arrays.copyOfRange(arrayList, index, counterValues + 1);
            arrayList = Arrays.copyOf(leftList, leftList.length + rightList.length);
            counterValues++;
            int j = leftList.length;
            for (int i = 0; i < rightList.length; i++) {
                arrayList[j] = rightList[i];
                j++;
            }
        }
    }

    /**
     * Remove the element at the given index from the list,
     * shifting all elements after it with one position down.
     * (does nothing if index is invalid)
     */
    public String remove(int index) {
        if (index < 0 || index >= counterValues) {
            return null;
        }

        String elem = arrayList[index];

        if (index == counterValues - 1) {
            arrayList = Arrays.copyOf(arrayList, index);
            counterValues--;
        }

        if (index == 0 && counterValues > 1) {
            arrayList = Arrays.copyOfRange(arrayList, index + 1, counterValues + 1);
            counterValues--;
        }

        if (index > 0 && index < counterValues - 1) {
            String[] leftList = Arrays.copyOf(arrayList, index);
            String[] rightList = Arrays.copyOfRange(arrayList, index + 1, counterValues);
            arrayList = Arrays.copyOf(leftList, counterValues - 1);
            int j = leftList.length;
            for (int i = 0; i < rightList.length; i++) {
                arrayList[j] = rightList[i];
                j++;
            }
            counterValues--;
        }

        return elem;
    }

    /**
     * Searches for the given value in the list, and returns the index
     * of its first apparition (or -1 if not found)
     */
    public int indexOf(String valueToFind) {
        int indexValue = -1;
        for (int i = 0; i < counterValues; i++) {
            if (arrayList[i].equals(valueToFind)) {
                indexValue = i;
            }
        }
        return indexValue;
    }

    /**
     * Returns a String description of the list, which includes all
     * elements (in the order in which they appear in list)
     */
    @Override
    public String toString() {
        if (counterValues == 0) {
            return "{}";
        }
        int i = 0;
        String values = arrayList[i];
        for (i = 1; i < counterValues; i++) {
            values = values + ", " + arrayList[i];
        }
        return "MyArrayList{" + values + "}";
    }


    /**
     * Some manual tests...
     */
    public static void main(String[] args) {

        MyArrayList list = new MyArrayList();
        System.out.println("\nBefore any action: " + list); //[]
        System.out.println("size: " + list.size());

        list.insert(0, "aa");
        list.insert(1, "bb");
        list.insert(2, "cc");
        list.insert(3, "dd");
        System.out.println("\nAfter adding 4 elements: " + list); //[aa, bb, cc, dd]
        System.out.println("size: " + list.size()); //4

        System.out.println("\nindexOf(aa): " + list.indexOf("aa")); //0
        System.out.println("indexOf(cc): " + list.indexOf("cc")); //2
        System.out.println("indexOf(xx): " + list.indexOf("xx")); //-1

        System.out.println("\nget(2): " + list.get(2)); //cc
        System.out.println("get(5): " + list.get(5)); //null

        list.insert(0, "ee");
        System.out.println("\nAfter inserting 'ee' at index 0: " + list);  //[ee, aa, bb, cc, dd]
        list.insert(3, "ff");
        System.out.println("After inserting 'ff' at index 3: " + list); //[ee, aa, bb, ff, cc, dd]


        list.set(5, "DD!");
        System.out.println("\nAfter update(5, 'DD!'): " + list); //[ee, aa, bb, ff, cc, DD!]
        list.set(10, "ZZ");
        System.out.println("After update(10, 'ZZ'): " + list); //[ee, aa, bb, ff, cc, DD!]


        String removed = list.remove(list.size() - 1);
        System.out.println("\nAfter removing last elem (" + removed + "): " + list); //[ee, aa, bb, ff, cc]

        removed = list.remove(0);
        System.out.println("\nAfter removing elem at index 0 (" + removed + "): " + list); //[aa, bb, ff, cc]

        removed = list.remove(3);
        System.out.println("After removing elem at index 3 (" + removed + "): " + list); //[aa, bb, ff]

        removed = list.remove(1);
        System.out.println("After removing elem at index 1 (" + removed + "): " + list); //[aa, ff]
    }
}
