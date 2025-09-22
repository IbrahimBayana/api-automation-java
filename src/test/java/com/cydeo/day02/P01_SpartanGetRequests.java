package com.cydeo.day02;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class P01_SpartanGetRequests {

    String url = "http://34.226.136.145:8000";

    @Test
    public void getAllSpartans() {

        Response response = RestAssured.given()
                .accept(ContentType.JSON)
                .when()
                .get(url + "/api/spartans");

        response.prettyPrint();

        int actualStatusCode = response.statusCode();
        Assertions.assertEquals(200, actualStatusCode);

        String actualContentType = response.contentType();

        System.out.println("actualContentType = " + actualContentType);
        System.out.println("response.header(\"Connection\") = " + response.header("Connection"));
        System.out.println("response.header(\"Date\") = " + response.header("Date"));
        System.out.println("response.header(\"Keep-Alive\") = " + response.header("Keep-Alive"));
        System.out.println("response.header(\"Transfer-Encoding\") = " + response.header("Transfer-Encoding"));

        boolean isDate = response.headers().hasHeaderWithName("Date");
        Assertions.assertTrue(isDate);
        //boolean isDate1 = response.headers().hasHeaderWithName("Date1");
        //Assertions.assertTrue(isDate1);
    }

    @Test
    public void getApiSpantans3() {

        Response response = RestAssured.given()
                .accept(ContentType.JSON)
                .when()
                .get(url + "/api/spartans/3485");

        response.prettyPrint();

        Assertions.assertEquals(200, response.statusCode());

        Assertions.assertEquals("application/json", response.contentType());
        Assertions.assertEquals("application/json", response.getContentType());
        Assertions.assertEquals(ContentType.JSON.toString(), response.header("Content-Type"));

        response.prettyPrint();
        Assertions.assertTrue(response.body().asString().contains("Selami"));

    }

    @Test
    public void getApiHello() {
        Response response = RestAssured.when().get(url + "/api/hello");

        response.prettyPrint();

        Assertions.assertEquals(200, response.statusCode());

        Assertions.assertEquals("text/plain;charset=UTF-8", response.contentType());
        Assertions.assertTrue( response.headers().hasHeaderWithName("Date"));
        Assertions.assertEquals("17", response.header("Content-Length"));

        Assertions.assertTrue( response.body().asString().equals("Hello from Sparta"));



    }
}
