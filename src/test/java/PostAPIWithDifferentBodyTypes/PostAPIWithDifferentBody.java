package PostAPIWithDifferentBodyTypes;//like in postman we have raw json,xml, etc..

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.testng.annotations.Test;

import java.io.File;

import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.when;


public class PostAPIWithDifferentBody {

    @Test
    public void bodyWithTextTest(){
        RestAssured.baseURI = "https://postman-echo.com";

        String payload = "Hello World";

        given()
                .contentType(ContentType.TEXT)
                .body(payload)
                    .when()
                        .post("/post")
                    .then()
                        .assertThat()
                        .statusCode(200);

    }

    @Test
    public void bodyWithJavaScriptTest(){
        RestAssured.baseURI = "https://postman-echo.com";
        String payload = "<script>\n" +
                "document.getElementById(\"demo\").innerHTML = 10.50;\n" +
                "</script>";

        given().log().all()
                .contentType("application/javascript; charset=UTF-8")//sometime data doesnt come up then use charset=UTF-8
                .body(payload)
                .when()
                .post("/post")
                .then().log().all()
                .assertThat()
                .statusCode(200);

    }

    @Test
    public void bodyWithHTMLTest(){
        RestAssured.baseURI = "https://postman-echo.com";
        String payload = "<html>\n" +
                "<body>\n" +
                "<h2>JavaScript Numbers</h2>\n" +
                "<p id=\"demo\"></p>\n" +
                "</body>\n" +
                "</html>\n";

        given().log().all()
                .contentType(ContentType.HTML)
                .body(payload)
                .when()
                .post("/post")
                .then().log().all()
                .assertThat()
                .statusCode(200);

    }

    @Test
    public void bodyWithXMLTest(){
        RestAssured.baseURI = "https://postman-echo.com";
        String payload = "<dependency>\n" +
                "            <groupId>org.testng</groupId>\n" +
                "            <artifactId>testng</artifactId>\n" +
                "            <version>7.11.0</version>\n" +
                "            <scope>test</scope>\n" +
                "        </dependency>";

        given().log().all()
                .contentType("application/xml; charset=UTF-8")
                .body(payload)
                .when()
                .post("/post")
                .then().log().all()
                .assertThat()
                .statusCode(200);
    }
//how woll you send multipart or attach file
    @Test
    public void bodyWithMultiPartTest(){
        RestAssured.baseURI = "https://postman-echo.com";


        given().log().all()
                .contentType(ContentType.MULTIPART)
                .multiPart("resume",new File("./src/test/resources/uploadFile/76444.pdf"))
                .multiPart("name","navya")
                .when()
                .post("/post")
                .then().log().all()
                .assertThat()
                .statusCode(200);
    }

    @Test
    public void bodyWithPDFTest(){
        RestAssured.baseURI = "https://postman-echo.com";
    //in postman it will be binary and select file
        given().log().all()
                .contentType("application/pdf")
                //content type is not mandatory for pdf, but it is good practice to use it
                .body(new File("/Users/jigna.chothani/Documents/For Users：Initial Setup manual（MacBook）.pdf"))
                .when()
                .post("/post")
                .then().log().all()
                .assertThat()
                .statusCode(200);
    }

    @Test
    public void bodyWithImageFileTest(){
        RestAssured.baseURI = "https://postman-echo.com";
        //in postman it will be binary and select file
        given().log().all()
                .contentType("image/jpeg")
                //content type is not mandatory for pdf, but it is good practice to use it
                .body(new File("/Users/jigna.chothani/Documents/ScreenShots/Screenshot 2025-06-24 at 9.02.48.png"))
                .when()
                .post("/post")
                .then().log().all()
                .assertThat()
                .statusCode(200);
    }









}
