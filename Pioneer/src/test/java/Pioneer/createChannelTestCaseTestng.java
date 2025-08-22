package Pioneer;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.http.ContentType;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class createChannelTestCaseTestng {


	    String baseUri = "http://103.255.144.132:8000";
	    String endpoint = "/cas/v1/createChannelInfo?apikey=2cb7e3df-017f-438c-a434-ca2962e363ea";

	    @BeforeClass
	    public void setup() {
	        RestAssured.baseURI = baseUri;
	    }

	    //  Test 1: Valid channel creation
	    @Test(priority=1)
	    public void testValidChannelCreation() {
	        int id = generateRandomId();
	        String name = "Channel_Valid_" + id;
	        System.out.println("Creating Channel with:");
	        System.out.println("Channel ID: " + id);
	        System.out.println("Channel Name: " + name);

	        String body = "{ \"channel_id\":" + id + ", \"channel_name\":\"" + name + "\", \"channel_type\":1, \"status\":0 }";

	        Response response = sendPostRequest(body);

	        Assert.assertEquals(response.getStatusCode(), 200);
	        Assert.assertEquals(response.jsonPath().getString("api_result"), "success");
	      //  Assert.assertEquals(response.jsonPath().getString("error_code"), "00000");
	        System.out.println("Status Code: " + response.getStatusCode());
	        System.out.println("Response: " + response.prettyPrint());
	    }

	    //  Test 2: Duplicate channel name (allowed)
	  	    @Test(priority=2)

	    public void testDuplicateChannelNameAllowed() {
	        String duplicateName = "Channel_DupName_" + generateRandomId();

	        // Create first channel with unique ID
	        int id1 = generateRandomId();
	        System.out.println("Creating Channel with:");
	        System.out.println("Channel ID: " + id1);
	        System.out.println("Channel Name: " + duplicateName);
	        
	        String body1 = "{ \"channel_id\":" + id1 + ", \"channel_name\":\"" + duplicateName + "\", \"channel_type\":0, \"status\":0 }";
	        Response res1 = sendPostRequest(body1);
	        Assert.assertEquals(res1.getStatusCode(), 200);
	        Assert.assertEquals(res1.jsonPath().getString("api_result"), "success");
	        System.out.println("Status Code: " + res1.getStatusCode());
	        System.out.println("Response: " + res1.prettyPrint());

	        // Create second channel with same name but different ID
	        int id2 = generateRandomId();
	        System.out.println("Creating Channel with:");
	        System.out.println("Channel ID: " + id2);
	        System.out.println("Channel Name: " + duplicateName);
	        String body2 = "{ \"channel_id\":" + id2 + ", \"channel_name\":\"" + duplicateName + "\", \"channel_type\":0, \"status\":0 }";
	        Response res2 = sendPostRequest(body2);
	        Assert.assertEquals(res2.getStatusCode(), 200);
	        Assert.assertEquals(res2.jsonPath().getString("api_result"), "success");
	        System.out.println("Status Code: " + res2.getStatusCode());
	        System.out.println("Response: " + res2.prettyPrint());
	    }

	    //  Test 3: Duplicate channel ID (should fail)
		    @Test(priority=3)
	    public void testDuplicateChannelIdFails() {
	        int fixedId = generateRandomId();
	        String name1 = "Channel_IDDup1_" + fixedId;
	        String name2 = "Channel_IDDup2_" + fixedId;

	        // First creation
	        String body1 = "{ \"channel_id\":" + fixedId + ", \"channel_name\":\"" + name1 + "\", \"channel_type\":1, \"status\":0 }";
	        Response res1 = sendPostRequest(body1);
	        Assert.assertEquals(res1.getStatusCode(), 200);
	        Assert.assertEquals(res1.jsonPath().getString("api_result"), "success");
	        System.out.println("Status Code: " + res1.getStatusCode());
	        System.out.println("Response: " + res1.prettyPrint());

	        // Second creation with same ID
	        String body2 = "{ \"channel_id\":" + fixedId + ", \"channel_name\":\"" + name2 + "\", \"channel_type\":1, \"status\":0 }";
	        Response res2 = sendPostRequest(body2);
	        Assert.assertEquals(res2.getStatusCode(), 500);
	        Assert.assertEquals(res2.jsonPath().getString("api_result"), "failure");
	      //  Assert.assertEquals(res2.jsonPath().getString("error_code"), "30003"); // Confirm this code matches your system
	        System.out.println("Status Code: " + res2.getStatusCode());
	        System.out.println("Response: " + res2.prettyPrint());
	    }

	    //  Test 4: Empty channel name (should fail)
		    @Test(priority=4)
	    public void testEmptyChannelNameFails() {
	        int id = generateRandomId();
	        String body = "{ \"channel_id\":" + id + ", \"channel_name\":, \"channel_type\":0, \"status\":1 }";

	        Response response = sendPostRequest(body);

	        Assert.assertEquals(response.getStatusCode(), 400);
	        Assert.assertEquals(response.jsonPath().getString("api_result"), "failure");
	     //   Assert.assertEquals(response.jsonPath().getString("error_code"), "30003");
	        System.out.println("Status Code: " + response.getStatusCode());
	        System.out.println("Response: " + response.prettyPrint());
	    }

	    //  Test 5: Empty channel ID (invalid JSON)
		    @Test(priority=5)
	    public void testEmptyChannelIdFails() {
	        String body = "{ \"channel_id\":, \"channel_name\":\"ChannelMissingID\", \"channel_type\":0, \"status\":1 }";

	        Response response = RestAssured
	                .given()
	                .contentType(ContentType.JSON)
	                .body(body)
	                .post(endpoint);

	        Assert.assertEquals(response.getStatusCode(), 400);  // Bad Request due to invalid JSON
	        System.out.println("Status Code: " + response.getStatusCode());
	        System.out.println("Response: " + response.prettyPrint());
	    }

	    //  Test 6: status = 1 (should work)
		    @Test(priority=6)
	    public void testWithStatusOne() {
	        int id = generateRandomId();
	        String name = "Channel_Status_" + id;
	        String body = "{ \"channel_id\":" + id + ", \"channel_name\":\"" + name + "\", \"channel_type\":0, \"status\":1 }";

	        Response response = sendPostRequest(body);

	        Assert.assertEquals(response.getStatusCode(), 200);
	        Assert.assertEquals(response.jsonPath().getString("api_result"), "success");
	        System.out.println("Status Code: " + response.getStatusCode());
	        System.out.println("Response: " + response.prettyPrint());
	    }

	    //  Test 7: channel_type = 0 (should work)
		    @Test(priority=7)
	    public void testWithChannelTypeZero() {
	        int id = generateRandomId();
	        String name = "Channel_Type0_" + id;
	        String body = "{ \"channel_id\":" + id + ", \"channel_name\":\"" + name + "\", \"channel_type\":0, \"status\":0 }";

	        Response response = sendPostRequest(body);

	        Assert.assertEquals(response.getStatusCode(), 200);
	        Assert.assertEquals(response.jsonPath().getString("api_result"), "success");
	        System.out.println("Status Code: " + response.getStatusCode());
	        System.out.println("Response: " + response.prettyPrint());
	    }

	    //  Helper method for POST request
		    private Response sendPostRequest(String body) {
		        System.out.println("=== REQUEST BODY ===");
		        System.out.println(body);

		        Response response = RestAssured
		                .given()
		                .contentType(ContentType.JSON)
		                .body(body)
		                .post(endpoint);

		        System.out.println("=== RESPONSE BODY ===");
		        response.prettyPrint(); 

		        return response;
		    }

	    //  Generate random ID (100–999 range)
	    private int generateRandomId() {
	        return 100 + (int)(Math.random() * 900);
	    }
	}
