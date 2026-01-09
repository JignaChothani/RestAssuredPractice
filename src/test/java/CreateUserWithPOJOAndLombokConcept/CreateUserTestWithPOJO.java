package CreateUserWithPOJOAndLombokConcept;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class CreateUserTestWithPOJO {

    public String getRandomemailId(){
        return "apiautomation"+System.currentTimeMillis()+"@opencart.com";
    }

//    public static void main(String[] args) {
//        User u1 = new User("Rajesh","rajesh@opencart.com","Male","Active");
//        System.out.println(u1);
//    }

    @Test
    public void addUserTest(){
        RestAssured.baseURI = "https://gorest.co.in";

        User user = new User("Rajesh",getRandomemailId(),"Male","Active");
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
}
