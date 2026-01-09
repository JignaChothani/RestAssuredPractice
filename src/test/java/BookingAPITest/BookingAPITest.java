package BookingAPITest;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class BookingAPITest {

    String tokenID;
    int newBookingId;

    @BeforeTest
    public void getToken() {
        RestAssured.baseURI = "https://restful-booker.herokuapp.com";

        Credentials credentials = new Credentials("admin","password123");

         tokenID = given()
                .contentType(ContentType.JSON)
                .body(credentials)
                .when()
                .post("/auth")
                .then()
                .assertThat()
                .statusCode(200)
                .extract()
                .path("token");
         System.out.println("Token ID is : " + tokenID);
    }

    @BeforeMethod
    public void setup(){
        newBookingId = createBooking();
    }

    @Test
    public void getBookingTest(){

        given().log().all()
                .pathParam("bookingId",newBookingId)
                .when()
                .get("/booking/{bookingId}")
                .then().log().all()
                .assertThat()
                .statusCode(200)
                .and()
                .body("firstname",equalTo("Jim"))
                .and()
                .body("bookingdates.checkin",equalTo("2018-01-01"));
    }

    @Test
    public void createBookingTest(){
        Assert.assertNotNull(newBookingId);
    }

    @Test
    public void updateBookingTest(){
        given().log().all()
                .contentType(ContentType.JSON)
                .header("Accept","application/json")
                .header("Cookie","token="+tokenID)
                .body("{\n" +
                        "    \"firstname\" : \"Jim\",\n" +
                        "    \"lastname\" : \"Brown\",\n" +
                        "    \"totalprice\" : 111,\n" +
                        "    \"depositpaid\" : true,\n" +
                        "    \"bookingdates\" : {\n" +
                        "        \"checkin\" : \"2018-01-01\",\n" +
                        "        \"checkout\" : \"2019-01-01\"\n" +
                        "    },\n" +
                        "    \"additionalneeds\" : \"Breakfast\"\n" +
                        "}")
                .when()
                    .put("/booking/{bookingId}",newBookingId)
                .then().log().all()
                    .assertThat()
                    .statusCode(200)
                    .and()
                    .body("firstname",equalTo("Jim"))
                    .and()
                    .body("additionalneeds",equalTo("Breakfast"));

    }

    @Test
    public void deleteBookingTest(){
        given().log().all()
                .pathParam("bookingId",newBookingId)
                .contentType(ContentType.JSON)
                .header("Cookie","token="+tokenID)
                .when()
                .delete("/booking/{bookingId}",newBookingId)
                .then().log().all()
                .assertThat()
                .statusCode(201);
    }

 public int createBooking(){
        RestAssured.baseURI = "https://restful-booker.herokuapp.com";
       int bookingId =  given()
                .contentType(ContentType.JSON)
                .body("{\n" +
                        "    \"firstname\" : \"Jim\",\n" +
                        "    \"lastname\" : \"Brown\",\n" +
                        "    \"totalprice\" : 111,\n" +
                        "    \"depositpaid\" : true,\n" +
                        "    \"bookingdates\" : {\n" +
                        "        \"checkin\" : \"2018-01-01\",\n" +
                        "        \"checkout\" : \"2019-01-01\"\n" +
                        "    },\n" +
                        "    \"additionalneeds\" : \"Breakfast\"\n" +
                        "}")
                .when()
                .post("/booking")
                .then().log().all()
                .extract().path("bookingid");
       System.out.println("Booking ID is : " + bookingId);
       return bookingId;
 }

}
