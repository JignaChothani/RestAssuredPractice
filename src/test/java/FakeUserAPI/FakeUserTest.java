package FakeUserAPI;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class FakeUserTest {

    @Test
    public void createFakeUserTest(){
        RestAssured.baseURI = "https://fakestoreapi.com";

        FakeUser.Address.Geolocation geolocation = new FakeUser.Address.Geolocation(-37.3159,81.1496);
        FakeUser.Address address = new FakeUser.Address("Gwenborough","Kulas Light",92998,"92998-3874",geolocation);
        FakeUser.Name name = new FakeUser.Name("Revathy","Verma");

        FakeUser fakeUser = new FakeUser("reavthy@dash.com","test", "test@123","1-540-236-7022",name,address);

        Response response = given().log().all()
                .body(fakeUser)
                .when()
                .post("/users")
                        .then()
                                .extract().path("id");
        response.prettyPrint();
    }
}
