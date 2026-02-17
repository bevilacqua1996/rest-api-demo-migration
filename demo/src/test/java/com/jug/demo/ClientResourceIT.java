package com.jug.demo;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

@QuarkusTest
public class ClientResourceIT {

    @Test
    public void testGetClients() {
        given()
          .when().get("/demo/v1/client")
          .then()
             .statusCode(200);
    }

    @Test
    public void testCreateClient() {
        given()
          .contentType("application/json")
          .body("{\"name\":\"IT Tester\",\"email\":\"it@example.com\"}")
          .when().post("/demo/v1/client")
          .then()
             .statusCode(201)
             .body("id", notNullValue(), "name", equalTo("IT Tester"), "email", equalTo("it@example.com"));
    }
}
