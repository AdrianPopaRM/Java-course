package teme.w13_web;

import static spark.Spark.get;
import static spark.Spark.post;

public class WebExample {
    public static void main(String[] args) {
        get("/hello", ((request, response) -> "hello, Cristi!"));

        get("/hello1/:name/:age/:city", (request, response) -> {
            String name = request.params(":name");
            String age = request.params(":age");
            String city = request.params(":city");
            return "Hello " + name + " with age " + age + " living in " + city;
        });

        get("/hello2", (request, response) -> {
            String name = request.queryParams("name");
            String age = request.queryParams("age");
            String city = request.queryParams("city");

            if (!name.isBlank() && !age.isBlank() && city != null) {
                return "Hello " + name + " with age " + age + " living in " + city;
            } else {
                response.status(400);
                return "Bad Request";
            }
        });

        //formular
        get("/hello3", (request, response) -> {
            return "Some info about you... <br/> <br/>" +
                    "<form method='POST'>" +
                    "<label>Name</label>" +
                    "<input type='text' name='username' required/>" +
                    "<br/> <br/>" +
                    "<p>Select your gender:</p>" +
                    "<input type='radio' name='gender' value='male'>" +
                    "<label for='male'>Male</label> <br/>" +
                    "<input type='radio' name='gender' value='female'>" +
                    "<label for='male'>Female</label>" +
                    "<br/> <br/>" +
                    "<label>Dance course</label>" +
                    "<select name='course'> id='course'" +
                    "<option value='Salsa'>Salsa</option>" +
                    "<option value='Bachata'>Bachata</option>" +
                    "<br/> <input type='submit' value='Submit'/>" +
                    "</form>";
        });

        post("/hello3", (request, response) -> {
            String name = request.queryParams("username");
            String course = request.queryParams("course");
            String gender = request.queryParams("gender");
            return "Hello " + name + ". You are " + gender + ".<br/>" +
                    "You choose to have " + course + " dance lessons.";
        });


    }
}
