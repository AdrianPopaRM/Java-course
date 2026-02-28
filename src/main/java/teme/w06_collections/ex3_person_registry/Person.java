package teme.w06_collections.ex3_person_registry;

import java.util.Objects;

class Person {

    private int cnp = 0;
    private String name = "";
    private int age = 0;
    private boolean hasVoted;

    Person(int cnp, String name, int age, boolean hasVoted) {
        if (cnp > 0) {
            this.cnp = cnp;
        }
        if (!name.equals("")) {
            this.name = name;
        }
        if (age > 0) {
            this.age = age;
        }
        this.hasVoted = hasVoted;
    }

    public int getCnp() {
        return cnp;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public boolean getHasVoted() {
        return hasVoted;
    }

    @Override
    public String toString() {
        return "Person{" + cnp + ", " + name + ", " + age +
                ", hasVoted= " + hasVoted + '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Person person = (Person) o;
        return cnp == person.cnp &&
                age == person.age &&
                hasVoted == person.hasVoted &&
                Objects.equals(name, person.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cnp, name, age, hasVoted);
    }
}
