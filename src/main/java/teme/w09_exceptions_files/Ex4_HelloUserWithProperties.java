package teme.w09_exceptions_files;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Properties;

class Ex4_HelloUserWithProperties {

    public static void main(String[] args) {

        String dataUser = "D:\\Workspace\\teme_cristian_rotariu\\src\\main\\resources\\user.properties";

        try (InputStream in = new FileInputStream(dataUser)) {

            Properties user = new Properties();
            user.load(in);

            if (user.getProperty("user.name").isEmpty()) {
                printsHelloUser(dataUser, user);
            } else {
                printsWelcomeBackUser(dataUser, user);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void printsHelloUser(String dataUser, Properties user) throws IOException {
        System.out.println("Hello stranger. Please enter your name:");
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        String nameUser = reader.readLine();
        user.setProperty("user.name", nameUser);
        user.setProperty("user.logintime", getDateAndTime());
        user.store(new FileOutputStream(dataUser), null);
        System.out.println("Hello " + user.getProperty("user.name") + ", nice to meet you!");
    }

    private static String getDateAndTime() {
        LocalDateTime dateTime = LocalDateTime.now();
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        String formattedDateTime = dateTime.format(dateTimeFormatter);
        return formattedDateTime;
    }

    private static void printsWelcomeBackUser(String dataUser, Properties user) throws IOException {
        System.out.println("Hello " + user.getProperty("user.name") +
                ", nice to see you again! Haven't seen you since " + user.getProperty("user.logintime"));
        user.setProperty("user.logintime", getDateAndTime());
        user.store(new FileOutputStream(dataUser), null);
    }
}
