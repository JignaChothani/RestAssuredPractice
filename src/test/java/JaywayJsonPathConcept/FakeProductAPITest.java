package JaywayJsonPathConcept;

//https://jsonpath.fly.dev/ ---> jsonpath evaluator will help to find the value

import com.jayway.jsonpath.JsonPath;
import com.jayway.jsonpath.ReadContext;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import java.util.List;
import java.util.Map;

public class FakeProductAPITest {

    @Test
    public void getProductAPIJsonTest(){
        RestAssured.baseURI = "https://fakestoreapi.com";

        Response response = RestAssured.given().when().get("/products");
        String jsonResponse = response.getBody().asString();

        ReadContext ctx = JsonPath.parse(jsonResponse);

        //single attribute:
        List<Integer> ids = ctx.read("$.[*].id");
        System.out.println(ids.size());
        System.out.println(ids);

        //two attribute:
        List<Map<String, Object>> twoAttrList = ctx.read("$.[*].['id','title']");
        System.out.println(twoAttrList.size());
        System.out.println(twoAttrList);

        for(Map<String, Object> map : twoAttrList){
            int id = (Integer)map.get("id");
            String title = (String)map.get("title");
            System.out.println("ID : " + id + " Title : " + title);
            System.out.println("----------------------------------");
        }

        //three attribute:
        List<Map<String, Object>> threeAttrList = ctx.read("$.[*].['id','title']");
        System.out.println(threeAttrList.size());
        System.out.println(threeAttrList);

        for(Map<String, Object> map : threeAttrList){
            int id = (Integer)map.get("id");
            String title = (String)map.get("title");
            String category = (String)map.get("category");
            System.out.println("ID : " + id);
            System.out.println("Title : " + title);
            System.out.println("Category : " + category);
            System.out.println("----------------------------------");
        }

        //fetching rating.rate(this is limitation it can be fetched with other attributes
        //nested attribute: can not be mixed with other attributes
        //$.[*].rating.rate
        List<Number> ratingList = ctx.read("$.[*].rating.rate");
        System.out.println(ratingList.size());
        System.out.println(ratingList);

        for(Number rating : ratingList){
            System.out.println("Rating is : " + rating);
            System.out.println("----------------------------------");
        }
        //filtering:

        // $[?(@.category == 'jewelery')].id
        // $[?(@.category == 'jewelery')].title
        // $[?(@.category == 'jewelery')].['id','title']

        List<Integer> jewlIds = ctx.read("$[?(@.category == 'jewelery')].id");
        System.out.println(jewlIds.size());
        System.out.println(jewlIds);

        for(Integer e : jewlIds){
            System.out.println("Jewel ids: " + e);
            System.out.println("----------------------------------");
        }


        List<Map<String, Object>> twoJwlAttrList = ctx.read("$[?(@.category == 'jewelery')].['id','title']");
        System.out.println(twoJwlAttrList.size());
        System.out.println(twoJwlAttrList);

        for(Map<String, Object> map1 : twoJwlAttrList){
            int id = (Integer)map1.get("id");
            String title = (String)map1.get("title");
            System.out.println("ID : " + id + " Title : " + title);
            System.out.println("----------------------------------");
        }

        List<Number> jewlRateList = ctx.read("$[?(@.category == 'jewelery')].rating.rate");
        System.out.println(jewlRateList.size());
        System.out.println(jewlRateList);

        for(Number d : jewlRateList){
            System.out.println("Rating is : " + d);
            System.out.println("----------------------------------");
        }

        //$[?((@.category == 'jewelery')&&(@.price < 10))].id --> list of integer
        //$[?((@.category == 'jewelery')&&(@.price < 10))].['id','title'] -> list of map
        //$[?((@.category == 'jewelery')&&(@.price < 10) && (@.rating.rate == 3))].['id']

        //contains
        //starts with
        //ends with
        //functions


        //using contains:
        List<Integer> singleId = ctx.read("$[?(@.title =~ /.*Backpack.*/i)].id");
        System.out.println("Contains id:" + singleId);

        //using starts with:
        List<Integer> startsWith = ctx.read("$[?(@.title =~ /^Fjallraven.*/i)].id");
        System.out.println("Starts with Fjallraven: " + startsWith);

        //using ends with:
        List<Integer> endsWith = ctx.read("$[?(@.title =~ /.*Laptops$/i)].id");
        System.out.println("Ends with Bag: " + endsWith);

        List<Number> prices = ctx.read("$[?(@.price > 50)].price");
        System.out.println("Prices greater than 50: " + prices);

        List<Integer> ids1 = ctx.read("$[?(@.price > 50)].id");
        System.out.println("Ids for Prices greater than 50: " + ids1);

        List<Double> rates = ctx.read("$[?(@.price > 50)].rating.rate");
        System.out.println("Rating Rate for Prices greater than 50: " + rates);

        List<Integer> counts = ctx.read("$[?(@.price > 50)].rating.count");
        System.out.println("Rating count for Prices greater than 50: " + counts);







    }
}