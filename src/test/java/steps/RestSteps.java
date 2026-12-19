package steps;

import com.google.gson.JsonParser;
import hooks.FruitServerHooks;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import jakarta.ws.rs.client.Client;
import jakarta.ws.rs.client.ClientBuilder;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.junit.jupiter.api.Assertions;
import org.testng.Assert;


public class RestSteps {
    private String responseBody;


    @When("the client requests GET \\/fruits")
    public void theClientRequestsGETFruits() {
        try (Client client = ClientBuilder.newClient();
             Response response = client
                     .target("http://localhost:" + FruitServerHooks.PORT + "/fruits")
                     .request(MediaType.APPLICATION_JSON_TYPE)
                     .get()) {
            Assertions.assertEquals(200, response.getStatus());
            responseBody = response.readEntity(String.class);

        }
    }

    @Then("the response should be JSON:")
    public void theResponseShouldBeJSON(String jsonExpected) {

        Assert.assertEquals(
                JsonParser.parseString(jsonExpected),
                JsonParser.parseString(responseBody),
                "Incorrect JSON representation");
    }
}
