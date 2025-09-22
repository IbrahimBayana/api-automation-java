package com.cydeo.day03;

import com.cydeo.utilities.SpartanTestBase;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static io.restassured.RestAssured.given;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class P03_SpartanWithResponsePath extends SpartanTestBase {

    @DisplayName("GET Spartan with Response Path")

    @Test
    public void test1() {
        Response response = given().accept(ContentType.JSON)
                //.pathParam("id", 3359)
                .when().get("/api/spartans");

        response.prettyPrint();

        assertEquals(200, response.getStatusCode());
        assertEquals("application/json", response.getContentType());

//        int id = response.path("id");
//        String name = response.path("name");
//        String gender = response.path("gender");


//        System.out.println("id + name+ gender = " + id +"\n" + name+"\n" + gender+"\n" );
//
//        assertEquals(3359, id);
//        assertEquals("Doe", name);
//        assertEquals("Male", gender);

//        int firstId= response.path("[0]id");
//        System.out.println("firstId = " + firstId);

        System.out.println("response.path(\"[1].id\") = " + response.path("[0].id"));
        System.out.println("response.path(\"[0].name\") = " + response.path("name[0]"));
        System.out.println("response.path(\"[0].name\") = " + response.path("gender[0]"));
        System.out.println("response.path(\"[0].gender\") = " + response.path("phone[0]"));
        System.out.println("response.path(\"[1].id\") = " + response.path("[1].id"));
        System.out.println("response.path(\"[1].name\") = " + response.path("[1].name"));
        System.out.println("response.path(\"[1].gender\") = " + response.path("[1].gender"));
        System.out.println("response.path(\"[1].phone\") = " + response.path("[1].phone"));
        System.out.println("response.path(\"name[-1]\") = " + response.path("name[-1]"));
        System.out.println("response.path(\"[-1].name\") = " + response.path("[-1].name"));

        List<String> allName = response.path("name");

        for (String eachNames : allName) {
            System.out.println(eachNames);
        }
    }
}
