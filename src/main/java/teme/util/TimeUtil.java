package teme.util;

public class TimeUtil {

    /**
     * Runs the given code, computes duration in millis and returns it
     */
    public static long timeIt(Runnable codeToRun) {
        return timeIt(null, codeToRun);
    }

    /**
     * Runs the given code, computes duration in millis and returns it,
     * optionally also displaying a message (if given description is not null/empty)
     */
    public static long timeIt(String description, Runnable codeToRun) {
        long startTime = System.currentTimeMillis();
        codeToRun.run();
        long time = System.currentTimeMillis() - startTime;
        if (description != null && !description.trim().isEmpty()) {
            System.out.printf("%s - took: %d ms\n", description, time);
        }
        return time;
    }
}
