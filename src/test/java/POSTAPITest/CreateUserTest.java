package POSTAPITest;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.testng.annotations.Test;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class CreateUserTest {
    //1. post-create a user -- userId--201
    //2. get-get a user -- /users/userId--200 with userID in response body
    //kind of chaining concept

    public String getRandomEmailId(){

        return "apiautomation"+System.currentTimeMillis()+"@opencart.com";
    }

    @Test
    public void createUserWithJSONFileWithStringReplacementTest() {
        //1. post -- create a user
        RestAssured.baseURI = "https://gorest.co.in/";

        String updatedJson;
        try {
            String emailId = getRandomEmailId();
            //convert json file content to String
            String rawJson = new String(Files.readAllBytes(Paths.get("./src/test/resources/jsons/user.json")));
            updatedJson = rawJson.replace("{{email}}", emailId);
        } catch (Exception e) {
            e.printStackTrace();
            return;
        }
        //fetching the userid from response body and use it in future calls
        Integer userID  = given()
                .header("Authorization", "Bearer 1bede13b6e25e3dcd9f418f8a962a37b53b23ff8a4acd4e862d75b8edf6cd01e")
                .contentType(ContentType.JSON)
                .body(updatedJson)
                .when()
                .post("/public/v2/users")
                .then()
                .assertThat()
                .statusCode(201)
                .extract()
                .path("id");
        System.out.println("User ID is : " + userID);
        System.out.println("----------------------------------");

        //2.get a user -- GET

        given().log().all()
                .header("Authorization", "Bearer 1bede13b6e25e3dcd9f418f8a962a37b53b23ff8a4acd4e862d75b8edf6cd01e")
                .when()
                .get("/public/v2/users/"+userID)
                .then().log().all()
                .assertThat()
                .statusCode(200)
                .and()
                .body("id", equalTo(userID));
    }

}

//java object(POJO) - plain old java object
//when you convert this POJO into any other format(json/xml/other) -- then it is serialization(marshalling)
//when you convert this format or any other format into POJO -- then it is deserialization(unmarshalling)
//in post call -- request body is in json form


//post--- request body is in json form
//POJO ----> json(serialization)
//response is in json form ----> POJO
//then convert json -->  pojo (deserialization)


//get call ---> no body in request body --- No Serialization required
//response is in json form ----> POJO
//then convert json to pojo ----> deserialization

//put and patch call --> body in request body -- serialization
//response is in json form ----> POJO -- deserialization'

//POJO- Plain old java object
//fields/vars--all fields shall be private variables
//methods --getters and setters shall be present - public --encapsulation concept
//constructors--default/parameterized constructor shall be present
//can not have any parent class/interface
//can not have any business logic
//only data carrier





