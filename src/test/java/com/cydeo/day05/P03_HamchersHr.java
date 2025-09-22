package com.cydeo.day05;

import com.cydeo.utilities.HrTestBase;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class P03_HamchersHr extends HrTestBase {
    @DisplayName("Get employees IT PROG with hemcrest")
    @Test
    public void test1() {

        List<String> names = Arrays.asList("Alexander", "Bruce", "David", "Valli", "Diana");
        given()
                .accept(ContentType.JSON)
                .queryParam("q", "{\"job_id\":\"IT_PROG\"}")
                .when()
                .get("/employees")
                .then()
                .statusCode(200)
                .and()
                .contentType("application/json")
                .and()
                .body("items.manager_id", everyItem(notNullValue()))
                .body("items.job_id", everyItem(equalTo("IT_PROG")))
                .body("items.salary", everyItem(greaterThan(3000)))
                .body("items.first_name", equalTo(names))
                .body("items.email", containsInAnyOrder("AHUNOLD", "BERNST", "DAUSTIN", "VPATABAL", "DLORENTZ"));
    }

    @Test
    public void test2() {
        JsonPath jsonPath = given()
                .log().ifValidationFails()
                .accept(ContentType.JSON)
                .when()
                .get("/regions")
                .then()
                .log().ifValidationFails()
                .assertThat()
                .statusCode(200)
                .contentType("application/json")
                .header("Date", notNullValue())
                .body("items[0].region_name", is(equalTo("Europe")))
                .body("items[0].region_id", is(equalTo(1)))
                .body("items", hasSize(4))
                .body("items.region_name", everyItem(notNullValue()))
                .body("items.region_name", containsInRelativeOrder("Europe", "Americas", "Asia", "Middle East and Africa"))
                .body("items.region_id", containsInRelativeOrder(1, 2, 3, 4))
                .extract().jsonPath();
        List<String> allRegionsNames = jsonPath.getList("items.region_name");
        System.out.println("allRegionsNames = " + allRegionsNames);


    }
}
