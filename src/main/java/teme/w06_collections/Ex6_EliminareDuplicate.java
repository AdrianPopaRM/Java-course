package teme.w06_collections;

import java.util.ArrayList;
import java.util.List;

/*
6. Write a method which receives a List of String values,
   and returns another list with the duplicates removed.
   Note that should return a new separate list, leaving the
   original list unchanged.
   (hint: there are at least 2 possible solutions, one of
    them quite short.  can you find them both?..)
 */
public class Ex6_EliminareDuplicate {
    public static void main(String[] args) {
        List<String> lista = List.of("ff", "bb", "c", "ff", "c", "c", "de");

        System.out.println("Fara duplicate: " + faraDuplicate(lista));
    }

    private static List<String> faraDuplicate(List<String> listaInitiala) {
        List<String> rezultat = new ArrayList<>();
        rezultat.add(listaInitiala.get(0));

        for (int i = 1; i < listaInitiala.size(); i++) {
            if (!rezultat.contains(listaInitiala.get(i))) {
                rezultat.add(listaInitiala.get(i));
            }
        }
        return rezultat;
    }
}
