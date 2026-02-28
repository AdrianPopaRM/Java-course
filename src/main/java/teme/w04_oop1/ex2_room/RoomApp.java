package teme.w04_oop1.ex2_room;

import teme.w04_oop1.ex1_person.Person;

class RoomApp {
    //just for manual testing of the Room class
    public static void main(String[] args) {
        Room firstRoom = new Room(3);
        //firstRoom.printAll();
        firstRoom.enter(new Person("Andrei", 1900, "red"));
        firstRoom.enter(new Person("Viorel", 191, "blue"));
        System.out.println(firstRoom.getOldest());

        Room secondRoom = new Room(3);
        //firstRoom.printAll();
        secondRoom.enter(new Person("Andrei", 191, "red"));
        secondRoom.enter(new Person("Viorel", 192, "blue"));
        System.out.println(secondRoom.getOldest());
        System.out.println(secondRoom.getNames("blue"));
    }
}
//TODO: define your Room class here (or in a separate file in same package)
//(using in it the existing Person class, done for previous exercise and placed in separate package)

