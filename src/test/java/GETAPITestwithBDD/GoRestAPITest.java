package GETAPITestwithBDD;

import static io.restassured.RestAssured.*;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class GoRestAPITest {

    @Test
    public void getSingleUserTest(){
        RestAssured.baseURI = "https://gorest.co.in/";
        Response response = given()
                .header("Authorization", "Bearer 1bede13b6e25e3dcd9f418f8a962a37b53b23ff8a4acd4e862d75b8edf6cd01e")
                    .when()
                        .get("/public/v2/users/7440243");

        System.out.println("status code is : " + response.statusCode());
        System.out.println("status line is : " + response.statusLine());

        Assert.assertEquals(response.statusCode(), 200);
        Assert.assertTrue(response.statusLine().contains("200 OK"));
        response.prettyPrint();
        //fetch the json response body
        JsonPath js = response.jsonPath();
        int UserId = js.getInt("id");
        System.out.println("User id is : " + UserId);
        Assert.assertEquals(UserId, 7440243);

        String name = js.getString("name");
        System.out.println("User name is : " + name);
        Assert.assertEquals(name, "Chandranath Bhattacharya");

        String status = js.getString("status");
        System.out.println("User status is : " + status);
        Assert.assertEquals(status, "active");
    }

    @Test
    public void getAllUsersTest(){
        RestAssured.baseURI = "https://gorest.co.in/";
        Response response = given()
                .header("Authorization", "Bearer 1bede13b6e25e3dcd9f418f8a962a37b53b23ff8a4acd4e862d75b8edf6cd01e")
                .when()
                .get("/public/v2/users");

        System.out.println("status code is : " + response.statusCode());
        System.out.println("status line is : " + response.statusLine());

        Assert.assertEquals(response.statusCode(), 200);
        Assert.assertTrue(response.statusLine().contains("200 OK"));
        response.prettyPrint();

        //fetch the json response body jsonpath() is method, JsonPath is class name

        JsonPath js = response.jsonPath();
        List<Integer> userIds = js.getList("id");
        System.out.println("User ids are : " + userIds);

        List<String> names = js.getList("name");
        System.out.println("User names are : " + names);
    }
}
