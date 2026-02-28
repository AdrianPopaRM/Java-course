package teme.w09_exceptions_files.ex3_persons_csv;

class Person implements Comparable<Person> {
    private final String name;
    private final String cnp;
    private final String phone;
    private final int height;

    public Person(String name, String cnp, String phone, int height) {
        this.name = name;
        this.cnp = cnp;
        this.phone = phone;
        this.height = height;
    }

    public String getName() {
        return name;
    }

    public String getCnp() {
        return cnp;
    }

    public String getPhone() {
        return phone;
    }

    public int getHeight() {
        return height;
    }


    String convertToLine() {
        return name + ", " + cnp + ", " + phone + ", " + height;
    }

    static Person convertFromLine(String line) {
        String[] personData = line.split(",");
        try {
            return new Person(personData[0].trim(), personData[1].trim(), personData[2].trim(), Integer.parseInt(personData[3]));
        } catch (Exception e) {
            System.out.println("Invalid person!");
            return null;
        }
    }

    @Override
    public int compareTo(Person other) {
        if (name.compareTo(other.name) != 0) {
            return name.compareTo(other.name);
        } else return height - other.height;
    }

    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", cnp=" + cnp +
                ", phone='" + phone + '\'' +
                ", height=" + height +
                '}';
    }
}
