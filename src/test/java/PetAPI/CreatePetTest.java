package PetAPI;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import java.util.Arrays;
import java.util.List;

import static io.restassured.RestAssured.given;
import static java.util.Arrays.asList;

public class CreatePetTest {

    @Test
    public void createPetTest(){

        RestAssured.baseURI = "https://petstore.swagger.io";

        PET.Category category = new PET.Category(1,"Dog");

        List<String> photoUrls = Arrays.asList("https://ex.com","https://dog.com");

        PET.Tags tag1 = new PET.Tags(1,"White");
        PET.Tags tag2 = new PET.Tags(2,"Black");
        List<PET.Tags> tags = asList(tag1,tag2);

        PET pet = new PET(101, "Ronney", "available", category, photoUrls, tags);

        //pojo to json: serialization
        Response response = given()
                .contentType(ContentType.JSON)
                .body(pet)
                .when()
                .post("/v2/pet");
        response.prettyPrint();

        //Deserialization: json to pojo
        ObjectMapper mapper = new ObjectMapper();
        try {
            PET petRes =  mapper.readValue(response.getBody().asString(), PET.class);
            System.out.println("----------------------------------");
            System.out.println("pet name: " + petRes.getName());
            System.out.println("pet Id: " + petRes.getId());
            System.out.println("pet status: " + petRes.getStatus());
            System.out.println("pet category name: " + petRes.getCategory().getName());
            System.out.println("pet category Id: " + petRes.getCategory().getId());
            System.out.println("pet photoUrl: " + petRes.getPhotoUrls());
            System.out.println("pet tags: " + petRes.getTags().get(0).getId());
            System.out.println("pet tags: " + petRes.getTags().get(0).getName());
            System.out.println("pet tags: " + petRes.getTags().get(1).getId());
            System.out.println("pet tags: " + petRes.getTags().get(1).getName());
            System.out.println("----------------------------------");
        }
        catch (JsonProcessingException e) {
            e.printStackTrace();}

    }
}
