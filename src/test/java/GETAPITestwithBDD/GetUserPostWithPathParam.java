package GETAPITestwithBDD;
import static io.restassured.RestAssured.*;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GetUserPostWithPathParam {

    @DataProvider
    public Object[][] getUserData() {
        return new Object[][]{
                {"8070210","Aut suus adfero molestias caelum."},
                {"8070204","Ambulo dolor similique universe sollers spiculum aliquid."},
                {"8070200","Beatus cumque clamo admoveo argumentum adopto defluo."}
        };
    }

    @Test(dataProvider = "getUserData")
    public void getUserPostWithPathParamTest(Object userId, Object title) {
        RestAssured.baseURI = "https://gorest.co.in";
        given().log().all()
                .header("Authorization", "Bearer 1bede13b6e25e3dcd9f418f8a962a37b53b23ff8a4acd4e862d75b8edf6cd01e")
                .pathParam("userId", userId)
                .when()
                .get("/public/v2/users/{userId}/posts")
                .then().log().all()
                .assertThat()
                .statusCode(200)
                .and()
                .body("title",hasItem(title));


    }

    @Test
    public void getUserWithPathParamUsingHashMap() {
        RestAssured.baseURI = "https://reqres.in/";

        Map<String,String> pathParamMap = new HashMap<String,String>();
        pathParamMap.put("firstpath", "api");
        pathParamMap.put("secondpath", "users");

        given().log().all()
                    .pathParams(pathParamMap)
                    .queryParam("page", 2)
                .when()
                    .get("/{firstpath}/{secondpath}")
                .then().log().all()
                    .assertThat()
                        .statusCode(200);

    }
}