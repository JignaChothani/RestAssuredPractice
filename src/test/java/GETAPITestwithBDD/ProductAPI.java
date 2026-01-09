package GETAPITestwithBDD;
//https://fakestoreapi.com/

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;


public class ProductAPI {


    @Test
    public void getProductsTest(){

        RestAssured.baseURI = "https://fakestoreapi.com/";
        Response response = given()
                .when()
                    .get("/products");

        System.out.println("status code is : " + response.statusCode());
        System.out.println("status line is : " + response.statusLine());

        response.prettyPrint();
        JsonPath js = response.jsonPath();
        List<Integer> ids = js.getList("id");
        System.out.println("Product ids are : " + ids);

        List<Double> prices = js.getList("price");
        System.out.println("Product prices are : " + prices);

        List<Double> rateList = js.getList("rating.rate");
        System.out.println("Product ratings are : " + rateList);

        List<Integer> countList = js.getList("rating.count");
        System.out.println("Product ratings count are : " + countList);

        for(int i=0;i<ids.size();i++){

            int id = ids.get(i);
            Object price = prices.get(i);//used double but it gave error so changed to object class
            Object rate = rateList.get(i);//used double but it gave error so changed to object class
            int count = countList.get(i);
            System.out.println("Product id is : " + id + " and price is : " + price + " and rating is : " + rate + " and count is : " + count);
        }

    }

    @Test
    public void getProductCountTest(){
        RestAssured.baseURI = "https://fakestoreapi.com/";
        //Builder pattern start from anywhere
        get("/products")
                .then().log().all()
                .assertThat()
                .statusCode(200)
                .and()
                .body("$.size()",equalTo(20)); //checking the size of the product list
    }
}
