package com.cydeo.day06;

import com.cydeo.utilities.HrTestBase;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;


import java.util.List;
import java.util.Map;

import static io.restassured.RestAssured.*;

public class P01_HRDeserialization extends HrTestBase {
    @DisplayName("GET/ location to deserialization into Java Collections")
    @Test
    public void test1() {

        Response response = given().accept(ContentType.JSON)
                .when().get("/locations/")
                .then().statusCode(200)
                .extract().response();

        JsonPath jsonPath= response.jsonPath();

        Map<String,Object> firstMap= jsonPath.getMap("items[0]");
        System.out.println("firstMap = " + firstMap);

        Map<String,Object> firstMapLinks= jsonPath.getMap("items[0].links[0]");
        System.out.println("firstMapLinks = " + firstMapLinks);

        List<Map<String, Object>> allLocationsMap = jsonPath.getList("items");
        for(Map<String, Object> eachLocation: allLocationsMap){
            System.out.println("eachLocation = " + eachLocation);
        }

        System.out.println("allLocationsMap.get(0) = " + allLocationsMap.get(0));

        System.out.println("allLocationsMap.get(0).Street = " + allLocationsMap.get(0).get("street_address"));
        System.out.println("allLocationsMap.get(0).City = " + allLocationsMap.get(0).get("city"));
        System.out.println("allLocationsMap.get(0).Links = " + allLocationsMap.get(0).get("links"));



    }
}
