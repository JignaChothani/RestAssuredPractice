package DeserializarionWithJSONArrayResponse;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;

public class GetAllUsersTest {

    @Test
    public void getAllUsersTest(){
        RestAssured.baseURI = "https://gorest.co.in/";
        Response response = given()
                .header("Authorization", "Bearer 1bede13b6e25e3dcd9f418f8a962a37b53b23ff8a4acd4e862d75b8edf6cd01e")
                .when()
                .get("/public/v2/users");
        response.prettyPrint();
        //deserialization --> json to pojo
        ObjectMapper objectMapper = new ObjectMapper();
        try {
            //JSON array as response ---> user class array
            User[] userRes = objectMapper.readValue(response.getBody().asString(), User[].class);
            for (User user : userRes) {
                System.out.println("----------------------------------");
                System.out.println("id:"+ user.getId() + " name:"+user.getName());
                System.out.println("email:"+user.getEmail());
                System.out.println("status:"+user.getStatus());
                System.out.println("gender:"+user.getGender());

            }
        } catch (JsonMappingException e) {
            e.printStackTrace();
        }catch (JsonProcessingException e){
            e.printStackTrace();
        }
    }
}
