package com.cydeo.day05;

import com.cydeo.utilities.SpartanTestBase;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.internal.common.assertion.Assertion;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;
import static org.junit.jupiter.api.Assertions.*;

public class P02_HamcrestSpartan extends SpartanTestBase {

    @DisplayName("GET Single Spantan with Hamcrest")
    @Test
    public void test1() {

        given().
                accept(ContentType.JSON)
                .pathParam("id", 3359)
                .when()
                .get("api/spartans/{id}")
                .then()
                .statusCode(200)
                .contentType("application/json")
                .body("id", is(3359),
                        "name", is("Doe"),
                        "gender", equalTo("Male"),
                        "phone", is(2406885625l));
    }

    @DisplayName("GET Single Spartan with Hamcrest")
    @Test
    public void test2() {

        given()
//                .log().all()
                .log().ifValidationFails()
                .accept(ContentType.JSON)
                .pathParam("id", 3359)
                .log().all()
                .when()
                .get("api/spartans/{id}").prettyPeek()
                .then()
                .log().ifValidationFails()
                .statusCode(200)
                .and()
                .contentType("application/json")
                .and()
                .body("id", is(3359))
                .and()
                .body("name", is("Doe"))
                //.body("gender", equalTo("Male"))
                .body("gender", equalTo("Male"))
                //.body("gender", equalTo("Males"))
                .body("phone", is(2406885625l));

    }

    @DisplayName("GET Single Spartan with LOGS")
    @Test
    public void test3() {

       JsonPath jsonPath= given().
                accept(ContentType.JSON)
                .pathParam("id", 3359)
                .when()
                .get("api/spartans/{id}")
                .then()
                .assertThat()
                .statusCode(200)
                .and()
                .contentType("application/json")
                .and()
                .body("id", is(3359))
                .and()
                .body("name", is("Doe"))
                .body("gender", equalTo("Male"))
                .body("phone", is(2406885625l)).extract().jsonPath();

        int id = jsonPath.getInt("id");
        String name = jsonPath.getString("name");
        System.out.println("id = " + id);
        System.out.println("name = " + name);
        int expectedId=3359;
        assertThat(id, is(expectedId));
        String expectedName = "Doe";
        assertThat(name, is(expectedName));

    }
}
