package teme.w04_oop1.ex0_time;

public class TimeUtils {

    public static String descriptionOf(Time t) {
        if (t.getHours() >= 12) {
            int hourPM = t.getHours() - 12;
            if (t.getHours() == 12) {
                hourPM = t.getHours();
            }
            return hourPM + ":" + t.getMinutes() + ":" + t.getSeconds() + " PM";
        }
        return t.getHours() + ":" + t.getMinutes() + ":" + t.getSeconds() + " AM";
    }

    public static Time findLatest(Time[] times) {
        Time latest = times[0];
        for (int i = 1; i < times.length; i++) {
            if (times[i].isAfter(latest)) {
                latest = times[i];
            }
        }
        return latest;
    }
}
