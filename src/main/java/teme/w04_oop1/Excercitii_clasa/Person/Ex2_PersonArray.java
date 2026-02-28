package teme.w04_oop1.Excercitii_clasa.Person;

import java.util.Arrays;

public class Ex2_PersonArray {
    public static void main(String[] args) {

        Person[] grup = new Person[]{
                new Person("Ionel", 10),
                new Person("Ana", 15, "black"),
                new Person("Maria", 7, "red"),
                new Person("Vasile", 45, "yellow"),
                new Person("Maria", 22, "brown"),
                new Person("Cristi", 16)
        };
        System.out.println("grupul contine: " +
                Arrays.toString(grup));

        System.out.println("\nall persons:");
        for (Person p : grup) {
            p.introduceYourself();
        }

        System.out.println("\npersons with age>14:");
        for (Person p : grup) {
            if (p.age >= 14) {
                p.introduceYourself();
            }
        }

        System.out.println("\npersons with age>14 and black hair:");
        for (Person p : grup) {
            if (p.age >= 14 && p.hairColor.equals("black")) {
                p.introduceYourself();
            }
        }

        System.out.println("\nSearching for Maria...");
        boolean found = false;
        for (int i = 0; i < grup.length; i++) {
            Person p = grup[i];
            if (p.getName().equals("Maria")) {
                System.out.println("Found Maria on index: " + i);
                p.introduceYourself();
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("No person named 'Maria' found!");
        }

        int maxAge = Integer.MIN_VALUE;
        Person oldest = null;
        for (Person p : grup) {
            if (maxAge < p.age) {
                maxAge = p.age;
                oldest = p;
            }
        }
        System.out.println("Max age: " + maxAge);
        System.out.println("Oldest person: ");
        if (oldest != null) {

            oldest.introduceYourself();
        }
    }
}
