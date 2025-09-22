package com.cydeo.day05;

import com.cydeo.utilities.SpartanTestBase;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static io.restassured.RestAssured.*;

public class P04_DeserializationToCollections extends SpartanTestBase {
    //@DisplayName("")
    @Test
    public void test1() {
        Response response = given()
                .accept(ContentType.JSON)
                .pathParam("id", 3359)
                .when()
                .get("/api/spartans/{id}")
                .then()
                .statusCode(200)
                .contentType("application/json")
                .extract().response();
        //response.prettyPrint();

        Map<String, Object> spartans = response.as(Map.class);
        System.out.println("spartans = " + spartans);

        int id = (int) spartans.get("id");
        System.out.println("id = " + id);


        String name = (String) spartans.get("name");
        System.out.println("name = " + name);

        //Solution 2 --> JsonPath
        JsonPath jsonPath = response.jsonPath();
        Map<String, Object> jsonPathMap = jsonPath.getMap("");
        System.out.println("jsonPathMap = " + jsonPathMap);


        int idJson = jsonPath.get("id");
        System.out.println("idJson = " + idJson);

        String nameJson = jsonPath.get("name");
        System.out.println("nameJson = " + nameJson);

    }
    @Test
    public void test2() {
        Response response = given()
                .accept(ContentType.JSON)
                .when()
                .get("/api/spartans/")
                .then()
                .statusCode(200)
                .contentType("application/json")
                .extract().response();
        //response.prettyPrint();

        List<Map<String,Object>> spartanList = response.as(List.class);
        for(Map<String,Object> map : spartanList){
            System.out.println("SpartanMap = " + map);
        }

        System.out.println("spartanList.get(3) = " + spartanList.get(3));
        System.out.println("spartanList.get(3).get(\"name\") = " + spartanList.get(3).get("name"));


    }
}
