package JaywayJsonPathConcept;

import com.jayway.jsonpath.JsonPath;
import com.jayway.jsonpath.ReadContext;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.Test;

public class JsonPathFunctionsTest {
    @Test
    public void getProductAPIJsonTest() {
        RestAssured.baseURI = "https://fakestoreapi.com";

        Response response = RestAssured.given().when().get("/products");
        String jsonResponse = response.getBody().asString();

        ReadContext ctx = JsonPath.parse(jsonResponse);

        Double minPrice = ctx.read("min($[*].price)");
        System.out.println("min price is: " + minPrice);

        Double maxPrice = ctx.read("max($[*].price)");
        System.out.println("max price is: " + maxPrice);

        Double avgPrice = ctx.read("avg($[*].price)");
        System.out.println("avg price is: " + avgPrice);

        Integer length = ctx.read("length($)");
        System.out.println("length is: " + length);

        Double sum = ctx.read("sum($[*].price)");
        System.out.println("sum is: " + sum);

        String concatD = ctx.read("concat($[*].price)");
        System.out.println("Concat: " + concatD);


    }
}
