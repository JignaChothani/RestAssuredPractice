package CreateUserWithPOJOAndLombokConcept;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class CreateAUserWithLombokTest {

    public String getRandomemailId() {
        return "apiautomation" + System.currentTimeMillis() + "@opencart.com";
    }

    @Test
    public void addUserWithLombokTest() {
        RestAssured.baseURI = "https://gorest.co.in";

        UserLombok user = new UserLombok("seema", getRandomemailId(), "female", "Active");
        //1. post --create user using POJO to JSON(serialization) using jackson(databind) library
        Integer userId  = given().log().all()
                .header("Authorization", "Bearer 1bede13b6e25e3dcd9f418f8a962a37b53b23ff8a4acd4e862d75b8edf6cd01e")
                .contentType(ContentType.JSON)
                .body(user)//passing pojo class
                .when()
                .post("/public/v2/users")
                .then().log().all()
                .assertThat()
                .statusCode(201)
                .extract()
                .path("id");
        System.out.println("User ID is : " + userId);
        System.out.println("----------------------------------");
        //2.get as user -- GET
        given().log().all()
                .header("Authorization", "Bearer 1bede13b6e25e3dcd9f418f8a962a37b53b23ff8a4acd4e862d75b8edf6cd01e")
                .when()
                .get("/public/v2/users/"+userId)
                .then().log().all()
                .assertThat()
                .statusCode(200)
                .and()
                .body("id",equalTo(userId));

    }

    @Test
    public void addUserWithLombokBuilderTest() {
        RestAssured.baseURI = "https://gorest.co.in";

        //Builder pattern using lombok
        UserLombok user = new UserLombok.UserLombokBuilder()
                .name("seema")
                .email(getRandomemailId())
                .gender("female")
                .status("Active")
                .build();

        System.out.println(user);

        //1. post --create user using POJO to JSON(serialization) using jackson(databind) library
        Integer userId  = given().log().all()
                .header("Authorization", "Bearer 1bede13b6e25e3dcd9f418f8a962a37b53b23ff8a4acd4e862d75b8edf6cd01e")
                .contentType(ContentType.JSON)
                .body(user)//passing pojo class
                .when()
                .post("/public/v2/users")
                .then().log().all()
                .assertThat()
                .statusCode(201)
                .extract()
                .path("id");
        System.out.println("User ID is : " + userId);

        System.out.println("----------------------------------");
        //2.get as user -- GET
        given().log().all()
                .header("Authorization", "Bearer 1bede13b6e25e3dcd9f418f8a962a37b53b23ff8a4acd4e862d75b8edf6cd01e")
                .when()
                .get("/public/v2/users/"+userId)
                .then().log().all()
                .assertThat()
                .statusCode(200)
                .and()
                .body("id",equalTo(userId));

    }

    @Test
    public void addUserWithLombokBuilderWithGetterTest() {
        RestAssured.baseURI = "https://gorest.co.in";

        //Builder pattern using lombok
        UserLombok user = new UserLombok.UserLombokBuilder()
                .name("seema")
                .email(getRandomemailId())
                .gender("female")
                .status("Active")
                .build();

        System.out.println(user);

        //1. post --create user using POJO to JSON(serialization) using jackson(databind) library
//        String name = given().log().all()
//                .header("Authorization", "Bearer 1bede13b6e25e3dcd9f418f8a962a37b53b23ff8a4acd4e862d75b8edf6cd01e")
//                .contentType(ContentType.JSON)
//                .body(user)//passing pojo class
//                .when()
//                .post("/public/v2/users")
//                .then().log().all()
//                .assertThat()
//                .statusCode(201)
//                .extract()
//                .path("name");
//        System.out.println("User name is : " + name);
//
//        Assert.assertEquals(name, user.getName());
        //getter will help me with validation or assertion

        Response response = given().log().all()
                .header("Authorization", "Bearer 1bede13b6e25e3dcd9f418f8a962a37b53b23ff8a4acd4e862d75b8edf6cd01e")
                .contentType(ContentType.JSON)
                .body(user)//passing pojo class
                .when()
                .post("/public/v2/users");

        JsonPath js = response.jsonPath();
        Assert.assertEquals(js.getString("name"), user.getName());
        Assert.assertEquals(js.getString("email"), user.getEmail());
        Assert.assertEquals(js.getString("gender"), user.getGender());
        Assert.assertEquals(js.getString("status"), user.getStatus());
        Assert.assertNotNull(js.getString("id"));




    }
}
