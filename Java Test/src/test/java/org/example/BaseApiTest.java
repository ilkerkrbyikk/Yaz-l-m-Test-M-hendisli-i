package org.example;

import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;
import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.BeforeAll;

public abstract class BaseApiTest {

    private static final String API_KEY = "free_user_3E5NKvNeoaxISn8aW7vRc3uNp74";

    @BeforeAll
    static void setup() {
        RestAssured.baseURI = "https://reqres.in";
        RestAssured.basePath = "/api";
    }

    protected RequestSpecification req() {
        return RestAssured.given()
                .header("x-api-key", API_KEY)
                .accept("*/*");
    }
}
