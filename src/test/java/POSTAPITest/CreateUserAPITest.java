package POSTAPITest;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.testng.annotations.Test;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;

import static io.restassured.RestAssured.given;


public class CreateUserAPITest {
//this way we can create user with json string or json file
    //using json string , it is ok for small request body but for huge request body it is not recommended

    public String getRandomEmailId(){

        return "apiautomation"+System.currentTimeMillis()+"@opencart.com";
    }


    @Test
    public void createUserWithJSONStringTest(){
        RestAssured.baseURI = "https://gorest.co.in/";

        String emailId = getRandomEmailId();
        given()
                .header("Authorization","Bearer 1bede13b6e25e3dcd9f418f8a962a37b53b23ff8a4acd4e862d75b8edf6cd01e")
                .contentType(ContentType.JSON)//ContentType.JSON is used to send json data//ContentType.XML is used to send xml data
                .body("{\n" +
                        "    \"name\":\"Tenali Ramakrishna\", \n" +
                        "    \"gender\":\"male\", \n" +
                        "    \"email\":\""+emailId+"\",\n" +
                        "    \"status\":\"active\"\n" +
                        "    }")
                .when()
                .post("/public/v2/users")
                .then()
                .assertThat()
                .statusCode(201);
    }
    //using json file
    @Test
    public void createUserWithJSONFileTest(){
        RestAssured.baseURI = "https://gorest.co.in/";
        given()
                .header("Authorization","Bearer 1bede13b6e25e3dcd9f418f8a962a37b53b23ff8a4acd4e862d75b8edf6cd01e")
                .contentType(ContentType.JSON)
                .body(new File("./src/test/resources/jsons/user.json"))
                .when()
                .post("/public/v2/users")
                .then()
                .assertThat()
                .statusCode(201);


    }

    @Test
    public void createUserWithJSONFileWithStringReplacementTest() {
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

    }


    //4. POJO - java object - serialization -- deserialization ---> jackson + lombok api

}
