package com.company.project.steps;

import com.company.project.api.ApiClient;
import com.company.project.core.ScenarioContext;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ApiSteps {
    private final ApiClient apiClient = new ApiClient();

    @When("the client requests GET {string}")
    public void theClientRequestsGet(String path) {
        ScenarioContext.put("lastResponse", apiClient.get(path));
    }

    @Then("the API response status should be {int}")
    public void theApiResponseStatusShouldBe(int expectedStatus) {
        Response response = (Response) ScenarioContext.get("lastResponse");
        assertEquals(expectedStatus, response.statusCode());
    }
}
