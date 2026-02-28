package teme.w14_web2;

import org.jetbrains.annotations.NotNull;
import spark.Request;
import spark.Response;

import java.util.Date;

import static spark.Spark.get;
import static spark.Spark.post;

public class HelloWebWorld67 {

    public static void main(String[] args) {
        get("/hello6", HelloWebWorld67::handleHomePage);
        post("/hello6", HelloWebWorld67::handleLogin);
        get("/logout", (request, response) -> {
            request.session().removeAttribute("name");
            response.redirect("/hello6");
            return null;
        });
    }

    private static String handleHomePage(Request request, Response response) {
        String currentName = request.session().attribute("name");
        if (currentName == null) {
            return loginPage(null, null);
        }
        return handleHomeContent(request, currentName);
    }

    @NotNull
    private static String handleHomeContent(Request request, String currentName) {
        String content = "<b>Hello, " + currentName + ", welcome back!</b> <br/>" +
                "<a href='/logout'>Forget me!</a>";

        String sessionInfo = "<br/> <br/> <b>Current session: <br/>" +
                "ID: " + request.session().id() +
                "<br/>Creation time: " + new Date(request.session().creationTime()) +
                "<br/>Last access: " + new Date(request.session().lastAccessedTime()) +
                "<br/>Expiration timeout: " + request.session().maxInactiveInterval() +
                "<br/>Attributes: " + request.session().attributes();
        return content + sessionInfo;
    }

    private static String handleLogin(Request request, Response response) {
        String username = request.queryParams("username");
        String password = request.queryParams("password");

        if (username.trim().isEmpty()) {
            return loginPage(username, "The username cannot be only spaces");
        }
        if ("lucian".equals(username)) {
            return loginPage(username, "This user is forbidden");
        }

        request.session().attribute("name", username);
        request.session().attribute("password", password);
        request.session().maxInactiveInterval(15);

        return handleHomeContent(request, username);
    }

    private static String loginPage(String name, String errorMessage) {
        String errorSection = errorMessage == null
                ? ""
                : "<h2 style='color: red'>" + errorMessage + "</h2>";
        String contentSection = "<h1>Login page</h1>" +
                "<br/>" +
                "<form method='POST'>" +
                "<label>Name</label>" +
                "<input type='text' name='username' required value='" + name + "'/>" +
                "<br/>" +
                "<label>Password</label>" +
                "<input type='password' name='password'/>" +
                "<br/>" +
                "<input type='submit' value='Login' />" +
                "</form>";
        return errorSection + contentSection;
    }
}