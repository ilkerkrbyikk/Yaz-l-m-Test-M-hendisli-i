package org.example;

import org.example.BaseApiTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.hamcrest.Matchers.*;

class ReqResApiRegressionTest extends BaseApiTest {

    private static final long MAX_RESPONSE_TIME_MS = 1500L;

    @Test
    @DisplayName("GET /users/2 ")
    void getUserById_shouldReturnExpectedDataUnderTimeLimit() {
        req()
                .log().all()
                .when()
                .get("/users/2")
                .then()
                .log().all()
                .statusCode(200)
                .time(lessThan(MAX_RESPONSE_TIME_MS))
                .body("data.id", equalTo(2))
                .body("data.email", equalTo("janet.weaver@reqres.in"))
                .body("data.first_name", equalTo("Janet"))
                .body("data.last_name", equalTo("Weaver"));
    }

    @Test
    @DisplayName("POST /users -> status 201, body checks, response time < threshold (JSON request body)")
    void createUser_shouldReturnCreatedUserUnderTimeLimit() {
        String requestBody = """
                {
                  "name": "ilker",
                  "job": "tester"
                }
                """;

        req()
                .log().all()
                .contentType("application/json")
                .body(requestBody)
                .when()
                .post("/users")
                .then()
                .log().all()
                .statusCode(201)
                .time(lessThan(MAX_RESPONSE_TIME_MS))
                .body("name", equalTo("ilker"))
                .body("job", equalTo("tester"))
                .body("id", notNullValue())
                .body("createdAt", notNullValue());
    }
}