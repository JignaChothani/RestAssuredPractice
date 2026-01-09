package GETAPITestwithBDD;

import static io.restassured.RestAssured.*;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GetUserWithQueryParam {
    @Test
    public void getUserTestsWithQueryParam() {
        RestAssured.baseURI = "https://gorest.co.in/";

        given()
                .header("Authorization",  "Bearer 1bede13b6e25e3dcd9f418f8a962a37b53b23ff8a4acd4e862d75b8edf6cd01e")
                .queryParam("name","chandranath")
                .queryParam("status","active")
                .when()
                .get("/public/v2/users")
                .then().log().all()
                .assertThat()
                .statusCode(200)
                .and()
                .contentType(ContentType.JSON);
    }

    @Test
    public void getUserTestsWithQueryParamUsingHashMap() {

        RestAssured.baseURI = "https://gorest.co.in/";

        Map<String,String> userQueryMap = new HashMap<String,String>();
        userQueryMap.put("name","chandranath");
        userQueryMap.put("status","active");
        userQueryMap.put("gender","male");

        given()
        .header("Authorization",  "Bearer 1bede13b6e25e3dcd9f418f8a962a37b53b23ff8a4acd4e862d75b8edf6cd01e")
        .queryParams(userQueryMap)
        .when()
        .get("/public/v2/users")
        .then().log().all()
        .assertThat()
        .statusCode(200)
        .and()
        .contentType(ContentType.JSON);
    }
}

