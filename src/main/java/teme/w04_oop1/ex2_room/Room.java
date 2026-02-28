package teme.w04_oop1.ex2_room;

import teme.w04_oop1.ex1_person.Person;

import java.util.Arrays;

public class Room {
    //fields
    public final int roomCapacity;
    public int numberOfPersons;
    public Person[] persons;

    //constructors
    public Room(int capacity) {
        this.roomCapacity = capacity;
        persons = new Person[roomCapacity];
    }

    //methods
    public int getCapacity() {
        return roomCapacity;
    }

    public int getCount() {
        return numberOfPersons;
    }

    public void printAll() {
        System.out.println("The room max capacity is for " + roomCapacity + " persons. " +
                "There are currently " + numberOfPersons + " persons in the room: ");

        for (int i = 0; i < numberOfPersons; i++) {
            System.out.println(persons[i]);
        }

    }

    public void enter(Person person) {
        if (numberOfPersons < roomCapacity) {

            if (numberOfPersons > 0 && isPresent(person.getName())) {
                System.out.println("There can't be 2 persons with the same name in the room.");
            } else {
                persons[numberOfPersons] = person;
                numberOfPersons++;
            }
        } else {
            System.out.println("The room is full. We can't add more persons in the room.");
        }
    }

    public boolean isPresent(String personName) {
        for (int i = 0; i < numberOfPersons; i++) {
            if (persons[i].getName().equals(personName)) {
                return true;
            }
        }
        return false;
    }

    public String getOldest() {
        if (numberOfPersons == 0) {
            return "";
        }
        Person oldestPerson = persons[0];
        for (int i = 1; i < numberOfPersons; i++) {

            if (persons[i].isOlderThan(oldestPerson)) {
                oldestPerson = persons[i];
            }
        }
        return oldestPerson.getName() + "(" + oldestPerson.getBirthYear() + ")";
    }

    public String[] getNames(String hairColor) {
        String[] personsWithHairColor = new String[]{};
        int i = 0;
        for (int j = 0; j < numberOfPersons; j++) {
            if (persons[j].getHairColor().equals(hairColor)) {
                personsWithHairColor = Arrays.copyOf(personsWithHairColor, personsWithHairColor.length + 1);
                personsWithHairColor[i] = persons[j].getName();
                i++;
            }
        }
        return personsWithHairColor;
    }

    public void exit(String personName) {
        int indexOfPerson = indexOf(personName);
        if (indexOfPerson > -1) {
            Person[] leftPeople = Arrays.copyOfRange(persons, 0, indexOfPerson);
            Person[] rightPeople = Arrays.copyOfRange(persons, indexOfPerson + 1, persons.length);

            persons = Arrays.copyOf(leftPeople, persons.length - 1);

            for (int i = 0; i < rightPeople.length; i++) {
                persons[i + leftPeople.length] = rightPeople[i];
            }
            numberOfPersons--;
        }
    }

    private int indexOf(String name) {
        for (int i = 0; i < numberOfPersons; i++) {
            if (persons[i].getName().equals(name)) {
                return i;
            }
        }
        return -1;
    }

}
