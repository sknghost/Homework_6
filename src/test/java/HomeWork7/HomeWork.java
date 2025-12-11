package HomeWork7;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class HomeWork {
    @DataProvider (name = "isbnData")
    public Object [][] isbnData(){
        return new Object[][]{
                {"9781449331818"},
                {"9781449337711"},
                {"9781449365035"},
                {"9781491904244"},


        };
    }
    @Test(dataProvider = "isbnData")
    public void getIsbn(String isbn){
        RestAssured.useRelaxedHTTPSValidation();
        RestAssured.baseURI = "https://bookstore.toolsqa.com/BookStore/v1";
        Response response = RestAssured
                .given()
                .header("accept","application/json")
                .queryParam("ISBN",isbn)
                .with()
                .get("/Book")
                .then()
                .extract().response();
        Assert.assertEquals(response.getStatusCode(),200,"status code must be 200");
        String actualISBN = response.jsonPath().getString(isbn);
        Assert.assertEquals(actualISBN,isbn,"match returned isbn");

    }
}
