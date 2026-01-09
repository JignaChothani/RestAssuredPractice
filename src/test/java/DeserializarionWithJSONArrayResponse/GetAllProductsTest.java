package DeserializarionWithJSONArrayResponse;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;

public class GetAllProductsTest {

    @Test
    public void getAllProductsAPITest(){
        RestAssured.baseURI = "https://fakestoreapi.com";

        Response response = given()
                .when()
                .get("/products");

        response.prettyPrint();
        //Deserialization --> json array to pojo
        ObjectMapper objectMapper = new ObjectMapper();
        try {
            Product[] products = objectMapper.readValue(response.getBody().asString(), Product[].class);
            for(Product product : products){
                System.out.println("----------------------------------");
                System.out.println("id: " + product.getId());
                System.out.println("title: " + product.getTitle());
                System.out.println("price: " + product.getPrice());
                System.out.println("category: " + product.getCategory());
                System.out.println("description: " + product.getDescription());
                System.out.println("image: " + product.getImage());
                System.out.println("rate: " + product.getRating().getRate());
                System.out.println("count: " + product.getRating().getCount());
                System.out.println("----------------------------------");
            }
        } catch (JsonMappingException e) {
            e.printStackTrace();
        } catch (JsonProcessingException e) {}

    }



}
