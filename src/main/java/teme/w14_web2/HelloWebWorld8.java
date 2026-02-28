package teme.w14_web2;

import org.jetbrains.annotations.NotNull;
import spark.Request;
import spark.Response;
import spark.Spark;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import static spark.Spark.get;
import static spark.Spark.post;

public class HelloWebWorld8 {
    public static void main(String[] args) {
        Spark.staticFileLocation("/hello8velocity");

        get("/hello8", HelloWebWorld8::handleHomePage);
        post("/hello8", HelloWebWorld8::handleLogin);
        get("/logout", (request, response) -> {
            request.session().removeAttribute("name");
            response.redirect("/hello8");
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
        Map<String, Object> model = new HashMap<>();
        model.put("name", currentName);
        model.put("reqId", request.session().id());
        model.put("time", new Date(request.session().creationTime()));
        model.put("lastTime", new Date(request.session().lastAccessedTime()));
        model.put("expTimeout", request.session().maxInactiveInterval());
        model.put("attributes", request.session().attributes());
        return SparkUtil.render(model, "/hello8velocity/hello.vm");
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
        Map<String, Object> model = new HashMap<>();
        model.put("name", name);
        model.put("errorMessage", errorMessage);

        return SparkUtil.render(model, "/hello8velocity/login.vm");
    }
}
