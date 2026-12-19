package fruit;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.util.List;

@Path("/fruits")
public class FruitService {

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Fruit> getAllFruits() {
        return getFruitsFromFile();
    }

    private List<Fruit> getFruitsFromFile() {
        String fruitJson = readJsonFruitFile();
        return buildListFromJson(fruitJson);
    }

    private String readJsonFruitFile() {
        try {
            return Files.readString(
                    java.nio.file.Path.of("fruit.json"),
                    StandardCharsets.UTF_8
            );
        } catch (NoSuchFileException e) {
            return "[]";
        } catch (IOException e) {
            throw  new UncheckedIOException("Cannot read fruit.json", e);
        }
    }

    private List<Fruit> buildListFromJson(String fruitJson) {
        final TypeToken<List<Fruit>> token = new TypeToken<List<Fruit>>() {};
        final Type type = token.getType();
        final Gson gson = new Gson();
        return  gson.fromJson(fruitJson, type);
    }


}
