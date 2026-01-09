package GETAPIWithNonBDD;

import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

import java.util.List;

public class GetContactsAPITest {
    @Test
    public void getContactsTest(){
        RestAssured.baseURI = "https://thinking-tester-contact-list.herokuapp.com";
        RequestSpecification request = RestAssured.given();

        request.header("Authorization", "Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJfaWQiOiI2OGEyYjNjNDNmNWQ0ZDAwMTViYTNiNTciLCJpYXQiOjE3NTU0OTMzMTZ9.3RsOqywlQHoremDZD4Ggyyz-6ujPDpq6OyNqK0zElIA");
        //request.queryParam();
        Response response = request.get("/contacts");
        System.out.println("status code is : " + response.statusCode());
        System.out.println("status line is : " + response.statusLine());

        response.prettyPrint();
        String contentType = response.header("Content-Type");
        System.out.println("Content type is : " + contentType);

        Headers headers = response.headers();
        List<Header> headersList = headers.asList();
        System.out.println("Headers size : " + headersList.size());

        for(Header e : headersList){
            String name = e.getName();
            String value = e.getValue();
            System.out.println( name + " : " + value);

            //log are not available at particular level, better not write .log.all better fetch individually
        }
    }

}
