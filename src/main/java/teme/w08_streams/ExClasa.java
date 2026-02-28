package teme.w08_streams;

import java.util.List;
import java.util.stream.Collectors;

public class ExClasa {
    public static void main(String[] args) {

        List<Integer> listaNumere = List.of(1, -2, -3, 3, 5, 4, 4, 8, 9);

        //1)
        List<Integer> doarPare =
                listaNumere
                        .stream()
                        .filter(x -> x % 2 == 0)
                        .collect(Collectors.toList());
        System.out.println(doarPare);

        //2)
        List<Integer> doarPareSiPozitive = listaNumere
                .stream()
                //.filter(x -> x % 2 == 0 && x > 0) //cu predicat mai complex
                .filter(x -> x % 2 == 0) //sau cu 2 pasi simpli de filtrare
                .filter(x -> x > 0)
                .collect(Collectors.toList());

        System.out.println(doarPareSiPozitive);

        //3)
        List<String> words = List.of("acasa", "de", "fa", "odata", "ceas", "a", "fost");

        List<String> listaCuvLungime3 =
                words
                        .stream()
                        .filter(x -> x.length() > 2)
                        .collect(Collectors.toList());
        System.out.println(listaCuvLungime3);

        List<String> listaSortatAlfa =
                words
                        .stream()
                        .sorted()
                        .collect(Collectors.toList());
        System.out.println(listaSortatAlfa);

        List<String> listaDistinctaSiAlfa =
                words
                        .stream()
                        .distinct()
                        .sorted()
                        .collect(Collectors.toList());
        System.out.println(listaDistinctaSiAlfa);

        List<String> listaInvAlfa =
                words
                        .stream()
                        .filter(s -> s.length() >= 2 && s.length() <= 6)
                        .sorted((s1, s2) -> s2.compareTo(s1))
                        .collect(Collectors.toList());
        System.out.println(listaInvAlfa);

        List<String> a =
                words
                        .stream()
                        .map(s -> s.toUpperCase())
                        .sorted()
                        .collect(Collectors.toList());

        List<String> b =
                words
                        .stream()
                        .filter(s -> !s.isEmpty())
                        .sorted((s1, s2) -> s2.compareTo(s1))
                        .collect(Collectors.toList());

        List<String> c =
                words
                        .stream()
                        .sorted((s1, s2) -> s1.length() - s2.length() == 0 ? s1.length() - s2.length() : s1.compareTo(s2))
                        .collect(Collectors.toList());

        System.out.println(c);

        List<Integer> listaNum =
                words
                        .stream()
                        .map(s -> s.length())
                        .sorted()
                        .collect(Collectors.toList());
        System.out.println(listaNum);

        List<Integer> numere = List.of(1, 2, 3, 4, 5, 7);

        long count =
                numere
                        .stream()
                        .distinct()
                        .count();

        long countPareSiPoz =
                numere
                        .stream()
                        .filter(i -> i % 2 == 0 && i > 0)
                        .count();

        long countE =
                words
                        .stream()
                        .filter(s -> s.toLowerCase().contains("e"))
                        .count();

        System.out.println(words
                .stream()
                .filter(s -> containsVowel(s))
                .count());

        System.out.println(numere
                .stream()
                .allMatch(n -> n >= 0 && n <= 100));

        System.out.println(numere.stream()
                .filter(n -> n % 2 == 0 && n > 10)
                .findFirst().orElse(-1));


    }

    static boolean containsVowel(String s) {
        s = s.toLowerCase();
        return s.contains("a") || s.contains("e") || s.contains("i") || s.contains("o") || s.contains("u");
    }
}
