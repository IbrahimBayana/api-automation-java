package com.cydeo.day03;

import com.cydeo.utilities.SpartanTestBase;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.apache.http.HttpStatus;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.*;

public class P01_SpartanWithParameters extends SpartanTestBase {
    @DisplayName("GET Spartan /api/spartans/{id} path param with 3359")
    @Test
    public void test1() {
        Response response = given().accept(ContentType.JSON)
                .and()
                .pathParam("id", 3359)
                .when()
                .get("/api/spartans/{id}");

        response.prettyPrint();
        assertEquals(200, response.statusCode());
        assertEquals(HttpStatus.SC_OK, response.getStatusCode());
        assertEquals("application/json", response.getContentType());
        assertTrue(response.getBody().asString().contains("Doe"));
    }

    @DisplayName("GET Spartan /api/spartans/{id} path param with invalid ID")
    @Test
    public void test2() {
        Response response = given().accept(ContentType.JSON)
                .and()
                .pathParam("id", 500)
                .when()
                .get("/api/spartans/{id}");
        response.prettyPrint();
        //assertEquals(404, response.statusCode());
        assertEquals(HttpStatus.SC_NOT_FOUND, response.getStatusCode());
        assertEquals("application/json", response.getContentType(), "Content-Type is not application/json");
        System.out.println("response.getContentType() = " + response.getContentType());
    }


    @DisplayName("GET Spartan /api/spartans/{id} path param with queryparameter")
    @Test
    public void test3() {
        Response response = given().accept(ContentType.JSON)
                .and()
                .queryParam("gender", "Male")
                .and()
                .queryParam("nameContains", "e")
                .when()
                .get("/api/spartans/search");
        response.prettyPrint();

        assertEquals(HttpStatus.SC_OK, response.getStatusCode());
        assertEquals("application/json", response.getContentType());
        assertTrue(response.body().asString().contains("Male"));
        assertTrue(response.body().asString().contains("Doe"));
    }

    @DisplayName("GET Spartan /api/spartans/{id} path param with queryparameter")
    @Test
    public void test4() {
        Map<String, Object>  queryMap=new HashMap<>();
        queryMap.put("gender", "Male");
        queryMap.put("nameContains", "e");



        Response response = given().accept(ContentType.JSON)
                .and()
                .queryParams(queryMap)
                .when()
                .get("/api/spartans/search");
        response.prettyPrint();

        assertEquals(HttpStatus.SC_OK, response.getStatusCode());
        assertEquals("application/json", response.getContentType());
        assertTrue(response.body().asString().contains("Male"));
        assertTrue(response.body().asString().contains("Doe"));
    }


}
