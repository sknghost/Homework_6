package HomeWork7;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CreateInvalidPassword {
    @Test
    public void ceateInvalidPassTest(){
        RestAssured.baseURI = "https://bookstore.toolsqa.com/Account/v1";
        UserData passInvalid = UserData
                .builder()
                .userName("Gela12")
                .password("zxcz")
                .build();
        Response response = RestAssured
                .given()
                .contentType(ContentType.JSON)
                .body(passInvalid)
                .when()
                .post("/User")
                .then()
                .extract()
                .response();
        Assert.assertEquals(response.getStatusCode(),400);
        String expectedMessage = "Passwords must have at least one non alphanumeric character, one digit ('0'-'9'), one uppercase ('A'-'Z'), one lowercase ('a'-'z'), one special character and Password must be eight characters or longer.";
        String atualMessage = response.jsonPath().getString("message");
        Assert.assertEquals(atualMessage,expectedMessage);


    }
}
