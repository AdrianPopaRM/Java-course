package teme.w09_exceptions_files;

class Parent {
    int value=5;

    void validate() {
        value = value + 10;
    }
}

class Child extends Parent {
    int value=5;

    void validate() {
        super.validate();
        value = value - 2;
    }
}

 class Test {
    public static void main(String[] args) {

        Child child = new Child();
        child.validate();
        System.out.println(child.value);
    }
}