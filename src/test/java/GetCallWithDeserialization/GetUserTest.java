package GetCallWithDeserialization;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class GetUserTest {

    @Test
    public void getSingleUserTest() {
        RestAssured.baseURI = "https://gorest.co.in/";
        Response response = given()
                .header("Authorization", "Bearer 1bede13b6e25e3dcd9f418f8a962a37b53b23ff8a4acd4e862d75b8edf6cd01e")
                .when()
                .get("/public/v2/users/8100906");
        response.prettyPrint();

        //deserialization --> json to pojo

        ObjectMapper objectMapper = new ObjectMapper();

        try{
            // User userRes = objectMapper.readValue(response.getBody().asString(), User.class);
            UserLombok userRes = objectMapper.readValue(response.getBody().asString(), UserLombok.class);

            System.out.println("user response is"+ userRes);
            Assert.assertEquals(userRes.getId(), 8100906);
            Assert.assertEquals(userRes.getName(), "Sen. Rukmin Kaur");
            Assert.assertEquals(userRes.getGender(), "male");
            Assert.assertEquals(userRes.getStatus(), "active");
        }
        catch (JsonProcessingException e){
            e.printStackTrace();
        }
    }
}
