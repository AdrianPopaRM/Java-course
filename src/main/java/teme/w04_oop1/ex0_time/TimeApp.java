package teme.w04_oop1.ex0_time;

/**
 * This is the main class for this exercise, which contains a main() method
 * and is used to test the separate Time class (to be defined)
 */
class TimeApp {

    //some manual tests of Time class
    public static void main(String[] args) {

        //TODO: uncomment these (and add more) when Time class is ready!

        Time t1 = new Time(1, 2, 3);
        Time t2 = new Time(10, 20, 30);
        System.out.println("t1 == t2 ?: " + (t1 == t2));
        System.out.println("t1: " + t1 + ", t2: " + t2);

        Time t3 = new Time(1, 10, 30);
        System.out.println(t3.toString());
        System.out.println(t3);
        System.out.println(t3.secondsSinceMidnight());

//        System.out.println("t1 is: " + t1.description());
//
//        Time t4 = new Time();
//        System.out.println("t4: " + t4.description());
//
//        Time t5 = new Time(2, 3, 4);
//        Time t6 = new Time(3, 4, 5);
//        System.out.println("Total seconds between " + t5.description() + " and " + t6.description()
//                + " is: " + t5.secondsSince(t6));

        //System.out.println(t6.getTime());
        System.out.println(t3.getHours());
        System.out.println(t3.getMinutes());
        System.out.println(t3.getSeconds());

        System.out.println(t3.toString());
        System.out.println(t3);

        System.out.println(TimeUtils.descriptionOf(t2));

    }

}

//TODO: define the new classes below (Time, TimeUtils - including necessary fields, constructors, methods...)

class Time {
    public static int createInstancesCounter = 0;
    private final int hours;
    private final int minutes;
    private final int seconds;

    Time(int hours, int minutes, int seconds) {
        if (hours >= 0 && hours < 24) {
            this.hours = hours;
        } else this.hours = 0;

        if (minutes >= 0 && minutes < 60) {
            this.minutes = minutes;
        } else this.minutes = 0;

        if (seconds >= 0 && seconds < 60) {
            this.seconds = seconds;
        } else this.seconds = 0;

        createInstancesCounter++;
    }

    Time() {
        this(23, 59, 59);
    }

    // Can't be static because the fields should be static (and are not),
    // which will make every Time instances (t1 , t2, t3) having the same field values
//    String description() {
//        return hours + ":" + minutes + ":" + seconds;
//    }


//    boolean equalsTime(Time time) {
//        if (time == null) return false;
//        return this.hours == time.hours
//                && this.minutes == time.minutes
//                && this.seconds == time.seconds;
//    }

    int secondsSinceMidnight() {
        return 3600 * this.hours + 60 * this.minutes + this.seconds;
    }

    int secondsSince(Time otherTime) {
        int totalSecondsForThis = this.secondsSinceMidnight();
        int totalSecondsForOtherTime = otherTime.secondsSinceMidnight();
        return totalSecondsForThis - totalSecondsForOtherTime;
    }

    int getHours() {
        return this.hours;
    }

    int getMinutes() {
        return this.minutes;
    }

    int getSeconds() {
        return this.seconds;
    }

    boolean isAfter(Time other) {
        if (secondsSince(other) > 0) return true;
        else return false;
    }

    @Override
    public String toString() {
        return hours + ":" + minutes + ":" + seconds;
    }
}

