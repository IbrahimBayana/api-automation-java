package com.cydeo.day03;

import com.cydeo.utilities.HrTestBase;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static io.restassured.RestAssured.*;
import static org.junit.jupiter.api.Assertions.*;

public class P04_HrWithResponsePath extends HrTestBase {
    @DisplayName("GET Request to countries with using Response Path")
    @Test
    public void test1(){
        Response response= given().accept(ContentType.JSON)
                .queryParam("q","{ \"region_id\": 2}")
                .when()
                .get("/countries");
        response.prettyPrint();

        System.out.println("response.path(\"items[1].country_name\") = " + response.path("items[1].country_name"));
        System.out.println("response.path(\"items[3].country_name\") = " + response.path("items[3].country_name"));
        System.out.println("response.path(\"items[2].links[0].href\") = " + response.path("items[2].links[0].href"));

        System.out.println("response.path(\"items[0].links[0].href\") = " + response.path("items[0].links[0].href"));
        System.out.println(" abs "+ response.path("items[0].links[0].href"));
        System.out.println("response.path(\"limit\") = " + response.path("limit"));
        System.out.println("response.path(\"hasMore\") = " + response.path("hasMore"));

        List<String> allCountry = response.path("items.country_name");

        for(String each : allCountry){
            System.out.println(each);
        }
        List<Integer> allRegionId = response.path("items.region_id");

        System.out.println("allRegionId = " + allRegionId);

        for(int eachId : allRegionId){
            assertEquals(2, eachId);
            System.out.println("Id: " + eachId);
        }
    }
}
