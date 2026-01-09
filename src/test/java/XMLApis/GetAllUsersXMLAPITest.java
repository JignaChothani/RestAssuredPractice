package XMLApis;

import com.fasterxml.jackson.dataformat.xml.XmlMapper;
import io.restassured.RestAssured;
import io.restassured.path.xml.XmlPath;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class GetAllUsersXMLAPITest {

    @Test
    public void getAllUsersTest(){

        RestAssured.baseURI="https://gorest.co.in";

        Response response = RestAssured.given()
                .when()
                .get("/public/v2/users.xml");
        String responseBody = response.getBody().asString();

        //create the object of xmlpath
        XmlPath xmlPath = new XmlPath(responseBody);

        //fetching the data:
        String objType = xmlPath.getString("objects.@type");
        System.out.println(objType);
        Assert.assertEquals(objType, "array");

        System.out.println("----------------------------------");
        List<String> idTypeList = xmlPath.getList("objects.object.id.@type");
        for (String id : idTypeList) {
            System.out.println("User id type is : " + id);
            Assert.assertEquals(id, "integer");
        }
        System.out.println("----------------------------------");
        //fetch all the id values/text
        List<Integer> idList = xmlPath.getList("objects.object.id");
        System.out.println("User ids is : " + idList);
        System.out.println("----------------------------------");
        List<String> nameTypeList = xmlPath.getList("objects.object.name");
        //System.out.println("User names is : " + nameTypeList);
        for (String name : nameTypeList) {
            System.out.println("User name type is : " + name);
            Assert.assertNotNull(name);
        }
        System.out.println("----------------------------------");
    }

    @Test
    public void getAllUserTestWithXmlDeserialization(){

        RestAssured.baseURI="https://gorest.co.in";
        Response response = RestAssured.given()
                .when()
                .get("/public/v2/users.xml");
        String responseBody = response.getBody().asString();
        //xml-->pojo: deserialization
        XmlMapper mapper = new XmlMapper();
        try {
            UserData userData = mapper.readValue(responseBody,UserData.class);
            System.out.println("----------------------------------");
            System.out.println("User id type is : " + userData.getObjects().get(0).getId().getValue());
            System.out.println("User name type is : " + userData.getObjects().get(0).getName());
            System.out.println("User email type is : " + userData.getObjects().get(0).getEmail());
            System.out.println("User gender type is : " + userData.getObjects().get(0).getGender());
            System.out.println("User status type is : " + userData.getObjects().get(0).getStatus());
            System.out.println("Object type: "+ userData.getType());
            System.out.println("id type: "+ userData.getObjects().get(0).getId().getType());
        }
        catch (Exception e){
            e.printStackTrace();
        }
    }
}