package com.cydeo.day03;

import com.cydeo.utilities.HrTestBase;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.apache.http.HttpStatus;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.*;

public class P02_HrWithParameters extends HrTestBase {

    @DisplayName("GET requestt /countries with region_id")
    @Test
    public void test1() {
        Response response = given().accept(ContentType.JSON)
                .queryParam("q","{ \"region_id\": 2}")
                .when()
                .get("/countries");
        response.prettyPrint();

        assertEquals(HttpStatus.SC_OK, response.getStatusCode());
        assertEquals("application/json", response.getContentType());

    }

}
