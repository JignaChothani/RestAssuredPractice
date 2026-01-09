package XMLPathQuery;

import io.restassured.RestAssured;
import io.restassured.path.xml.XmlPath;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import java.util.List;

public class XMLPathTest {

    @Test
    public void mrDataXmlTest(){

        Response response = RestAssured.given()
                .when()
                .get("https://ergast.com/api/f1/2017/drivers.xml");

        String responseBody = response.getBody().asString();

        XmlPath xmlPath = new XmlPath(responseBody);
        List<String> circuitNames = xmlPath.getList("MRData.CircuitTable.Circuit.CircuitName");
        System.out.println("total circuits: " + circuitNames.size());

    }
}
