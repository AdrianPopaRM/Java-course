package teme.w14_web2;

import spark.Spark;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static spark.Spark.get;

public class DemoVelocity {
    public static void main(String[] args) {

        Spark.staticFileLocation("/public");

        // cu html direct inserat
        get("/demo", (request, response) -> {
            return "<h1> Hello, World!</h1>" +
                    "<br>" +
                    "<i> How are you?...</i><br>" +
                    "<img src='earth.jpg' height='300'>";
        });

        // folosind velocity template pt html
        get("/demo2", (request, response) -> {
            Map<String, Object> model = new HashMap<>();
            List<ModelItem> items = new ArrayList<>();
            items.add(new ModelItem(1, "firstItem"));
            items.add(new ModelItem(2, "secondItem"));
            model.put("items", items);
            model.put("isEdit", false);
            return SparkUtil.render(model, "demo.vm"); // located in the resources directory
        });
    }

}

