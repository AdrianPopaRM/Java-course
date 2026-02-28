package teme.w14_web2.time_server;

import spark.Request;
import spark.Response;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import static spark.Spark.get;

public class TimeServer {
    public static void main(String[] args) {
        get("/time", TimeServer::showDateAndTime_v1);

        get("/time2", TimeServer::showDateAndTime_v2);
    }

    private static String showDateAndTime_v2(Request request, Response response) {
        Map<String, Object> model = new HashMap<>();
        model.put("date", getCurrentDate());
        model.put("time", getCurrentTime());
        model.put("percent", percentOfTime());
        return SparkUtil.render(model, "w14_web/time_server.vm");
    }

    private static String showDateAndTime_v1(Request request, Response response) {
        String currentDateStr = "<meta http-equiv='refresh' content='5'>" +
                "Date: " + getCurrentDate() + "</br>" +
                "Time: " + getCurrentTime() + "</br>" +
                "Percent: " + percentOfTime() + "% </br>" +
                "<button type='reset' onClick='location.reload()' >Refresh</button>";

        return currentDateStr;
    }

    private static String getCurrentDate() {
        Date currentDate = new Date();
        SimpleDateFormat formatDate = new SimpleDateFormat("dd/MM/yyyy");
        return formatDate.format(currentDate);
    }

    private static String getCurrentTime() {
        Date time = new Date();
        SimpleDateFormat formatTime = new SimpleDateFormat("HH:mm:ss");
        return formatTime.format(time);
    }

    private static String percentOfTime() {
        double aDayInSeconds = 24 * 60 * 60;

        double percent = (double) (currentSeconds() / aDayInSeconds * 100);

        return String.format("%.2f", percent);
    }

    private static int currentSeconds() {
        Date time = new Date();
        SimpleDateFormat formatHour = new SimpleDateFormat("HH");
        SimpleDateFormat formatMinutes = new SimpleDateFormat("mm");
        SimpleDateFormat formatSeconds = new SimpleDateFormat("ss");

        int valueOfCurrentHours = Integer.parseInt(formatHour.format(time));
        int valueOfCurrentMinutes = Integer.parseInt(formatMinutes.format(time));
        int valueOfCurrentSeconds = Integer.parseInt(formatSeconds.format(time));

        return 60 * 60 * valueOfCurrentHours + 60 * valueOfCurrentMinutes + valueOfCurrentSeconds;
    }
}
