package com.automation.client;

import com.automation.config.ConfigManager;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.util.Map;

public class ApiClient {
    
    static {
        RestAssured.baseURI = ConfigManager.getBaseUrl();
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
    }

    public static RequestSpecification getRequestSpec() {
        return RestAssured.given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON);
    }

    public static Response post(String endpoint, Object body) {
        return getRequestSpec()
                .body(body)
                .when()
                .post(endpoint);
    }

    public static Response post(String endpoint, Object body, Map<String, String> headers) {
        RequestSpecification spec = getRequestSpec();
        if (headers != null) {
            spec.headers(headers);
        }
        return spec.body(body)
                .when()
                .post(endpoint);
    }
}