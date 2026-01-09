package GETAPITestwithBDD;

//Request: urk, headers, auth,payload,query params,path params
//Response: status code, headers, body

//BDD: Given, When, Then(given means arrange, when means act, then means assert)
//AAA pattern: Arrange, Act, Assert


import static io.restassured.RestAssured.*;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.hamcrest.Matchers;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ContactsAPIsTest {

    @BeforeMethod
    public void setup(){
        RestAssured.baseURI = "https://thinking-tester-contact-list.herokuapp.com";
    }

    @Test(priority = 1)
    public void getContactsAPITest(){

        given().log().all()
            .header("Authorization", "Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJfaWQiOiI2OGEyYjNjNDNmNWQ0ZDAwMTViYTNiNTciLCJpYXQiOjE3NTU0OTMzMTZ9.3RsOqywlQHoremDZD4Ggyyz-6ujPDpq6OyNqK0zElIA")
                .when()
                    .get("/contacts")
                        .then().log().all()
                            .statusCode(200)
                                .and()
                                   .contentType(ContentType.JSON);

        //builder pattern example , method chaining
        //in selenium we use in action class
       }

    @Test(priority = 3)
    public void getContactsAPIAuthErrorTest() {
        //Negative test case

        String errorMsg = given().log().all()
                .header("Authorization", "Bearer Nnn.eyJfaWQiOiI2OGEyYjNjNDNmNWQ0ZDAwMTViYTNiNTciLCJpYXQiOjE3NTU0OTMzMTZ9.3RsOqywlQHoremDZD4Ggyyz-6ujPDpq6OyNqK0zElIA")
                .when()
                .get("/contacts")
                .then()
                .extract()
                .path("error");
              //  .then().log().all()
              //  .statusCode(401);
        System.out.println(errorMsg);
        Assert.assertEquals(errorMsg, "Please authenticate.");
    }

}
