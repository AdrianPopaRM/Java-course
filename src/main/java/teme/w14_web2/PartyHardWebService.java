package teme.w14_web2;

import com.google.gson.Gson;

import java.util.HashMap;
import java.util.Map;

import static spark.Spark.*;

public class PartyHardWebService {

    private static Map<String, Guest> guests = new HashMap<>();

    public static void main(String[] args) {
        guests.put("Andrei", new Guest("Andrei", 0));
        guests.put("Cristi", new Guest("Cristi", 1));

        //read
        get("/guests", (request, response) -> {
            //return guests.keySet().stream().collect(Collectors.joining());

            response.type("application/json");
            String guestsAsJson = new Gson().toJson(guests);
            return guestsAsJson;
        });

        //create
        post("/guest/:name", (request, response) -> {
            response.type("application/json");
            String name = request.params(":name");
            String body = request.body();
            Guest newGuest = new Gson().fromJson(body, Guest.class);

            if (guests.containsKey(name)) {
                response.status(400);
                return "Bad request - guest already exists";
            }

            guests.put(name, newGuest);
            response.status(201);
            return "Added new guest";
        });

        //update
        put("/guest/:name/:extraGuest", (request, response) -> {
            response.type("application/json");
            String name = request.params(":name");
            String extraGuestStr = request.params(":extraGuest");
            int extraGuest = Integer.parseInt(extraGuestStr);

            if (guests.containsKey(name)) {
                guests.put(name, new Guest(name, extraGuest));
            } else {
                response.status(404);
                return name + " is not an existing guest";
            }

            response.status(200);
            return "Updated guest " + name;
        });

        //delete
        delete("/guest/:name", (request, response) -> {
            response.type("application/json");
            String name = request.params(":name");

            if (guests.containsKey(name)) {
                guests.remove(name);
            } else {
                response.status(404);
                return name + " is not an existing guest";
            }

            response.status(200);
            return "The guest " + name + " was removed";
        });
    }
}

class Guest {
    private String name;
    private int extraGuest;

    public Guest(String name, int extraGuest) {
        this.name = name;
        this.extraGuest = extraGuest;
    }

    public String getName() {
        return name;
    }

    public int getExtraGuest() {
        return extraGuest;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setExtraGuest(int extraGuest) {
        this.extraGuest = extraGuest;
    }
}