package XMLApis;

import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.Test;

public class FormulaOneAPITest {

    @Test
    public void getFormulaOneTest(){

        RestAssured.baseURI="https://ergast.com";
        Response response = RestAssured.given()
                .when()
                .get("/api/f1/2017/circuits.xml");

        String responseBody = response.getBody().asString();
        //deserialization --> xml to pojo
        XmlMapper mapper = new XmlMapper();
        try{
            MRData mrData = mapper.readValue(responseBody, MRData.class);
            System.out.println(mrData.getSeries());
            System.out.println(mrData.getUrl());
            System.out.println(mrData.getLimit());
            System.out.println(mrData.getTotal());

            String season = mrData.getCircuitTable().getSeason();
            System.out.println("season is : " + season);
            System.out.println("----------------------------------");

            System.out.println(mrData.getCircuitTable().getCircuits().get(0).getCircuitId());
            System.out.println(mrData.getCircuitTable().getCircuits().get(0).getCircuitName());
            System.out.println(mrData.getCircuitTable().getCircuits().get(0).getLocation().getCountry());
        }
        catch (Exception e){
            e.printStackTrace();
        }
    }
}
