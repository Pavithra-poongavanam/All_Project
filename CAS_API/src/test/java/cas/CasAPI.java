package cas;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class CasAPI {
	
	    private final String baseUrl = "http://103.255.144.132:8000/cas/v1/";
	    private final String apiKey = "2cb7e3df-017f-438c-a434-ca2962e363ea";

	    @BeforeClass
	    public void setup() {
	        RestAssured.baseURI = baseUrl;
	    }

	    @Test(priority = 1)
	    public void testCreateChannelWithValidData() {
	        String payload = "{"
	            + "\"channel_id\": 28,"
	            + "\"channel_name\": \"channel28\","
	            + "\"channel_type\": 0,"
	            + "\"status\": 0"
	            + "}";

	        Response response = RestAssured
	            .given()
	                .queryParam("apikey", apiKey)
	                .contentType(ContentType.JSON)
	                .body(payload)
	            .when()
	                .post("createChannelInfo")
	            .then()
	                .extract().response();

	        System.out.println("Response: " + response.getBody().asString());
	        Assert.assertEquals(response.statusCode(), 200);
	    }

	    @Test(priority = 2)
	    public void testCreateChannelWithDuplicateName() {
	        String payload = "{"
	            + "\"channel_id\": 26,"
	            + "\"channel_name\": \"channel25\",  // Duplicate name"
	            + "\"channel_type\": 0,"
	            + "\"status\": 0"
	            + "}";

	        Response response = RestAssured
	            .given()
	                .queryParam("apikey", apiKey)
	                .contentType(ContentType.JSON)
	                .body(payload)
	            .when()
	                .post("createChannelInfo")
	            .then()
	                .extract().response();
	        System.out.println("Response: " + response.getBody().asString());
	        Assert.assertEquals(response.statusCode(), 400);  
	    }
	    @Test(priority = 3)
	    public void testCreateChannelWithDuplicateID() {
	        String payload = "{"
	            + "\"channel_id\": 26,"//duplicate id
	            + "\"channel_name\": \"channel25\", "
	            + "\"channel_type\": 0,"
	            + "\"status\": 0"
	            + "}";

	        Response response = RestAssured
	            .given()
	                .queryParam("apikey", apiKey)
	                .contentType(ContentType.JSON)
	                .body(payload)
	            .when()
	                .post("createChannelInfo")
	            .then()
	                .extract().response();

	        System.out.println("Response: " + response.getBody().asString());
	        Assert.assertEquals(response.statusCode(), 500);  
	    }

	    
	    @Test(priority = 4)
	    public void testCreateChannelWithEmptyChannelName() {
	        String payload = "{"
	            + "\"channel_id\": 27,"
	            + "\"channel_name\": \"\","
	            + "\"channel_type\": 0,"
	            + "\"status\": 0"
	            + "}";

	        Response response = RestAssured
	            .given()
	                .queryParam("apikey", apiKey)
	                .contentType(ContentType.JSON)
	                .body(payload)
	            .when()
	                .post("createChannelInfo")
	            .then()
	                .extract().response();

	        System.out.println("Response: " + response.getBody().asString());
	        Assert.assertEquals(response.statusCode(), 200);  // Assuming a 400 Bad Request error for empty channel name
	    }

	    @Test(priority = 5)
	    public void testCreateChannelWithEmptyChannelId() {
	        String payload = "{"
	            + "\"channel_id\": ,  // Empty channel id (invalid)"
	            + "\"channel_name\": \"channel27\","
	            + "\"channel_type\": 0,"
	            + "\"status\": 0"
	            + "}";

	        Response response = RestAssured
	            .given()
	                .queryParam("apikey", apiKey)
	                .contentType(ContentType.JSON)
	                .body(payload)
	            .when()
	                .post("createChannelInfo")
	            .then()
	                .extract().response();

	        System.out.println("Response: " + response.getBody().asString());
	        Assert.assertEquals(response.statusCode(), 400);  //correct
	    }

	    @Test(priority = 6)
	    public void testCreateChannelWithStatus1() {
	        String payload = "{"
	            + "\"channel_id\": 28,"
	            + "\"channel_name\": \"channel28\","
	            + "\"channel_type\": 0,"
	            + "\"status\": 1"  // Status as 1
	            + "}";

	        Response response = RestAssured
	            .given()
	                .queryParam("apikey", apiKey)
	                .contentType(ContentType.JSON)
	                .body(payload)
	            .when()
	                .post("createChannelInfo")
	            .then()
	                .extract().response();

	        System.out.println("Response: " + response.getBody().asString());
	        Assert.assertEquals(response.statusCode(), 200);  
	    }

	    @Test(priority = 7)
	    public void testCreateChannelWithChannelType0() {
	        String payload = "{"
	            + "\"channel_id\": 29,"
	            + "\"channel_name\": \"channel29\","
	            + "\"channel_type\": 0,  "// Channel type as 0
	            + "\"status\": 0"
	            + "}";

	        Response response = RestAssured
	            .given()
	                .queryParam("apikey", apiKey)
	                .contentType(ContentType.JSON)
	                .body(payload)
	            .when()
	                .post("createChannelInfo")
	            .then()
	                .extract().response();

	        System.out.println("Response: " + response.getBody().asString());
	        Assert.assertEquals(response.statusCode(), 200);  
	        
	        
	    }
	    
	    
	}


	
	
	