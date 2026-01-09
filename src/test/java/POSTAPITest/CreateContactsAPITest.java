package POSTAPITest;

import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

import java.util.List;
public class CreateContactsAPITest {

    @Test
    public void postContactsUsingJSONFileTest() {
        RestAssured.baseURI = "https://thinking-tester-contact-list.herokuapp.com";
        RequestSpecification request = RestAssured.given();

        request.header("Authorization", "Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJfaWQiOiI2OGEyYjNjNDNmNWQ0ZDAwMTViYTNiNTciLCJpYXQiOjE3NTU0OTMzMTZ9.3RsOqywlQHoremDZD4Ggyyz-6ujPDpq6OyNqK0zElIA");
        //request.queryParam();
        Response response = request.get("/contacts");
    }
}
