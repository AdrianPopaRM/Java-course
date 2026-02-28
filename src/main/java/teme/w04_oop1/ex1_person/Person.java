package teme.w04_oop1.ex1_person;

public class Person {

    private String name;
    private int birthYear;
    private String hairColor;

    public Person(String name, int birthYear) {
        this(name, birthYear, "brown");
    }

    public Person(String name, int birthYear, String hairColor) {
        this.name = name;
        this.birthYear = birthYear;
        this.hairColor = hairColor;
    }

    public String getName() {
        return name;
    }

    public int getBirthYear() {
        return birthYear;
    }

    public String getHairColor() {
        return hairColor;
    }

    public void setHairColor(String hairColor) {
        if (hairColor.trim().equals("")) {
            System.out.println("Culoare invalida!");
        } else this.hairColor = hairColor;
    }

    public boolean isOlderThan(Person other) {
        return this.getBirthYear() < other.getBirthYear();
    }

    public String toString() {
        return "My name is " + this.name + ". I was born in "
                + this.birthYear + " and i have "
                + this.hairColor + " hair color.";
    }

    public int getAgeInYear(int year) {
        if (this.birthYear < year) {
            return year - this.birthYear;
        }
        return 0;
    }
}
