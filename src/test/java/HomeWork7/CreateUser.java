package HomeWork7;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;



public class CreateUser {
    @Test
    public void CreateUserTest(){
        RestAssured.baseURI = "https://bookstore.toolsqa.com/Account/v1";

        UserData newUser = UserData
                .builder()
                .userName("Gela1")
                .password("Password1!")
                .build();

        Response response = RestAssured
                .given()
                .contentType(ContentType.JSON)
                .body(newUser)
                .when()
                .post("/User")
                .then()
                .extract()
                .response();
        Assert.assertEquals(response.getStatusCode(),201);
        String userID = response.jsonPath().getString("userID");
        Assert.assertNotNull(userID);



    }
}
