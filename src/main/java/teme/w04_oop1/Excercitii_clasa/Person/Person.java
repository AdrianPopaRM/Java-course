package teme.w04_oop1.Excercitii_clasa.Person;

public class Person {

    //fielduri (variabile pt date)
    private String name;
    int age;
    String hairColor; //null by default

    //constructori
    public Person(String name, int age) {
        //this.name = name;
        //this.age = age;
        //this.hairColor = "black";

        //call the other more complete constructor
        this(name, age, "black");
    }

    public Person(String name, int age, String hairColor) {
        this.name = name;
        this.age = age;
        this.hairColor = hairColor;
    }

    //metode (care lucreaza cu datele curente)
    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name.trim().equals("")) {
            System.out.println("Nume invalid: '" + name + "'");
        } else {
            this.name = name;
        }
    }

    public void work(String action) {
        System.out.println(this.name +
                " is doing action: " + action);
    }

    public void introduceYourself() {
        System.out.println(
                "I am " + name +
                        ", I am " + age + " years old, " +
                        "and have " + hairColor + " hair color");
    }
}
