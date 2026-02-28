package teme.w05_oop2.ex4_list;

/**
 * Interface to be implemented by both MyArrayList and MyLinkedList (copied from week 4),
 * specifying the generic behavior of a list (basically their common behavior)
 */
public interface MyList {

    int size();

    void insert(int index, String newValue);

    String get(int index);

    void set(int index, String newValue);

    int indexOf(String valueToFind);

    String remove(int index);

}
