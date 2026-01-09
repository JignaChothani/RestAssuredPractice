package PutCallWithBDD;
//post call--post-->get
//get call--post-->get
//put call--post-->get-->update(put)-->get
//patch call--post-->get-->update(patch)-->get
//delete call--post-->get-->delete-->get

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class UpdateUserTest {

    public String getRandomemailId(){
        return "apiautomation"+System.currentTimeMillis()+"@opencart.com";
    }


    @Test
    public void addUserTest(){
        RestAssured.baseURI = "https://gorest.co.in";

   User user = new User("Rajesh",getRandomemailId(),"male","inactive");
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
        //3. put
        user.setName("Seema Automation");
        user.setStatus("active");
        given()
                .header("Authorization", "Bearer 1bede13b6e25e3dcd9f418f8a962a37b53b23ff8a4acd4e862d75b8edf6cd01e")
                .body(user)
                .when()
                .put("/public/v2/users/"+userId)
                .then()
                .assertThat()
                .statusCode(200)
                .body( "id",equalTo(userId))
                .body( "name",equalTo(user.getName()))
                .body( "status",equalTo(user.getStatus()));
        //4.get as user -- GET
        given().log().all()
                .header("Authorization", "Bearer 1bede13b6e25e3dcd9f418f8a962a37b53b23ff8a4acd4e862d75b8edf6cd01e")
                .when()
                .get("/public/v2/users/"+userId)
                .then().log().all()
                .assertThat()
                .statusCode(200).and()
                .body("id",equalTo(userId))
                .body("name",equalTo(user.getName()))
                .body("status",equalTo(user.getStatus()));


    }



    //4.get

}
