package com.cydeo.day04;

import com.cydeo.utilities.HrTestBase;
import static io.restassured.RestAssured.*;
import static io.restassured.internal.common.assertion.Assertion.*;
import static org.junit.jupiter.api.Assertions.*;

import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;


public class P02_HrWithJsonPath extends HrTestBase {
    @DisplayName("GET all/contries")
    @Test
    public void test1(){
         Response response= get("/countries");
         //response.prettyPrint();

        JsonPath jsonPath = response.jsonPath();

        System.out.println("jsonPath.getString(\"items[2].country_name\") = " + jsonPath.getString("items[2].country_name"));
        System.out.println("jsonPath.getString(\"items[2,3].country_name\") = " + jsonPath.getString("items[2,3].country_name"));
        System.out.println("jsonPath.getString(\"items[-1].country_name\") = " + jsonPath.getString("items[-1].country_name"));

        List<String> list = jsonPath.getList("items.findAll {it.region_id==2}.country_name");
        System.out.println("list = " + list);
        for(String str : list){
            System.out.println(str);
        }

    }

    @Test
    public void test2(){
        Response response= given().accept(ContentType.JSON)
                .and()
                .queryParam("limit", 200)
                .when().get("/employees");
        //response.prettyPrint();
        assertEquals(200, response.statusCode());
        JsonPath jsonPath = response.jsonPath();
        List<String>email = jsonPath.getList("items.email");
        System.out.println("email = " + email);

        List<String> emailsIT = jsonPath.getList("items.findAll {it.job_id=='IT_PROG'}.email");
        System.out.println("emailsIT = " + emailsIT);
        System.out.println("emailsIT.size() = " + emailsIT.size());

        List<String> listName = jsonPath.getList("items.findAll {it.salary>10000}.first_name");
        System.out.println("listName = " + listName);
        System.out.println("Max Salary = " + jsonPath.getString("items.max {it.salary}.first_name") + " : "+ jsonPath.getString("items.max {it.salary}.salary")  );
        System.out.println("Min Salary = " + jsonPath.getString("items.min {it.salary}.first_name") + " : "+ jsonPath.getString("items.min {it.salary}.salary")  );
    }
}
