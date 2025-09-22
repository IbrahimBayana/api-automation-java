package com.cydeo.day02;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.*;
import static org.junit.jupiter.api.Assertions.*;

public class P02_NegativeSpantanTests {
    @BeforeAll
    public static void init() {
        RestAssured.baseURI = "http://34.226.136.145:8000";

    }
    @DisplayName("GET - All Spartans - Accept, application/json - 200")
    @Test
    public void getAllSpartans() {
        Response response = given()
                .accept(ContentType.JSON)
                .when()
                .get("/api/spartans");

        assertEquals(200, response.getStatusCode());
        response.prettyPrint();

    }


    @DisplayName("Accept, application/xml - 406")
    @Test
    public void xmlTest() {
       Response response= given().accept(ContentType.XML)
                .when().get("/api/spartans/10");
       assertEquals(406, response.getStatusCode());
       assertEquals("application/xml;charset=UTF-8", response.getContentType());

    }
}
