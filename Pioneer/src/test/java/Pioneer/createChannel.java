package Pioneer;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.http.ContentType;
import java.util.Random;

public class createChannel {

		    public static void main(String[] args) {
		        // Generate random channel ID and name
		        int channelId = new Random().nextInt(1000); 
		        String channelName = "channel" + channelId;
		        
		        System.out.println("Creating Channel with:");
		        System.out.println("Channel ID: " + channelId);
		        System.out.println("Channel Name: " + channelName);


		        RestAssured.baseURI = "http://103.255.144.132:8000";

		        String requestBody = "{\n" +
		                "    \"channel_id\":" + channelId + ",\n" +
		                "    \"channel_name\": \"" + channelName + "\",\n" +
		                "    \"channel_type\": 1,\n" +
		                "    \"status\": 0\n" +
		                "}";

		        Response response = RestAssured
		                .given()
		                .contentType(ContentType.JSON)
		                .body(requestBody)
		                .post("/cas/v1/createChannelInfo?apikey=2cb7e3df-017f-438c-a434-ca2962e363ea");

		        System.out.println("Status Code: " + response.getStatusCode());
		        System.out.println("Response: " + response.prettyPrint());

		        if (response.getStatusCode() == 200) {
		            System.out.println("Channel created successfully.");
		        } else {
		            System.out.println("Failed to create channel.");
		        }
		    }
		}

		
	

