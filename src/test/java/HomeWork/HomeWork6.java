package HomeWork;

import io.restassured.RestAssured;
import org.json.JSONObject;
import org.testng.Assert;
import org.testng.annotations.Test;
import io.restassured.response.*;



public class HomeWork6 {
    @Test
    public void firstTask(){
        RestAssured.baseURI = "https://bookstore.toolsqa.com/BookStore/v1";
        RestAssured.useRelaxedHTTPSValidation();


        String isbn = "9781449325862";
        Response response = RestAssured
                .given()
                .header("accept","application/json")
                .queryParam("ISBN",isbn)
                .when()
                .get("/Book")
                .then()
                .extract().response();
        int statusCode = response.getStatusCode();
        System.out.println(response.getStatusCode());
        System.out.println(response.body().asString());



        String author = response.jsonPath().getString("author");
        String publisher = response.jsonPath().getString("publisher");

        Assert.assertEquals(statusCode,200,"check status code");
        Assert.assertEquals(author, "Richard E. Silverman");
        Assert.assertEquals(publisher, "O'Reilly Media", "publisher mismatch");



    }
    @Test
    public void secondTask(){
        RestAssured.baseURI = "https://bookstore.toolsqa.com/Account/v1";
        JSONObject requestBody = new JSONObject();
        requestBody.put("userName","Test");
        requestBody.put("password","Te@1");

        Response response =RestAssured
                .given()
                .header("Content-Type","application/json")
                .header("Accept","application/json")
                .body(requestBody.toString())
                .when()
                .post("/User")
                .then()
                .extract().response();

        System.out.println(response.body().asString());

        int statusCode = response.getStatusCode();
        Assert.assertEquals(statusCode, 201, "check if status code is 201");

        String userID = response.jsonPath().getString("userID");
        Assert.assertNotNull(userID, "check if userID is returned");




    }
    @Test
    public void thirdTask() {

        RestAssured.baseURI = "https://bookstore.toolsqa.com/Account/v1";

        JSONObject requestBody = new JSONObject();
        requestBody.put("userName", "ttest");
        requestBody.put("password", "1234");

        Response response = RestAssured
                .given()
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .body(requestBody.toString())
                .when()
                .post("/User")
                .then()
                .extract().response();

        Assert.assertEquals(response.getStatusCode(), 400, "status code must be 400");
        String message = response.jsonPath().getString("message");
        Assert.assertEquals(message,
                "Passwords must have at least one non alphanumeric character, one digit ('0'-'9'), one uppercase ('A'-'Z'), one lowercase ('a'-'z'), one special character and Password must be eight characters or longer.",
                "check if message is correct"
        );

    }
}
