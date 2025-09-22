package com.cydeo.day06;

import com.cydeo.pojo.Spartan;
import com.cydeo.utilities.SpartanTestBase;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.MatcherAssert.*;
import static org.hamcrest.Matcher.*;

public class P02_SpartanDeserizalicationPOJO extends SpartanTestBase {
    @DisplayName("GET/ location to deserialization to POJO Spartan Classe")
    @Test
    public void test1() {
        Response response = given().accept(ContentType.JSON)
                .pathParam("id", 3359)
                .when().get("/api/spartans/{id}").prettyPeek()
                .then()
                .statusCode(200)
                .extract().response();

        System.out.println("--------RESPONSE---------");

        Spartan spartan = response.body().as(Spartan.class);
        spartan.setId(1);
        spartan.setName("John");
        spartan.setGender("M");
        spartan.setPhone(123456);


        spartan.setId(2);
        spartan.setName("Max");
        spartan.setGender("F");
        spartan.setPhone(123457);

        //System.out.println("spartan.getId() = " + spartan.getId());

        for (String each : spartan.toString().split(",")) {
            System.out.println("each: " + each);
        }
    }

}
