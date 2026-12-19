package steps;

import com.google.gson.Gson;
import fruit.Fruit;
import io.cucumber.java.DataTableType;
import io.cucumber.java.en.Given;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;

public class FruitSteps {

    @Given("the system knows about the following fruit:")
    public void theSystemKnowsAboutTheFollowingFruit(List<Fruit> fruitList) {
        Gson gson = new Gson();
        try(PrintWriter writer = new PrintWriter("fruit.json", StandardCharsets.UTF_8)) {
            writer.println(gson.toJson(fruitList));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @DataTableType
    public Fruit fruitEntry(Map<String, String> row) {
        Fruit fruit = new Fruit();
        fruit.setName(row.get("name"));
        fruit.setColor(row.get("color"));
        return fruit;
    }

}
