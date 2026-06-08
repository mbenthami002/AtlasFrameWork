package com.company.project.api;

import com.company.project.core.TestConfig;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class ApiClient {
    private final String baseUrl;

    public ApiClient() {
        this.baseUrl = TestConfig.get("api.base.url");
    }

    private RequestSpecification request() {
        return RestAssured.given()
                .baseUri(baseUrl)
                .contentType("application/json")
                .accept("application/json")
                .relaxedHTTPSValidation();
    }

    public Response get(String path) {
        return request().when().get(path);
    }

    public Response post(String path, Object body) {
        return request().body(body).when().post(path);
    }
}
