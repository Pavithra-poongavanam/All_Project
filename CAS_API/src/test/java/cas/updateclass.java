package cas;
import org.testng.annotations.Test;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

public class updateclass {
	
	    private String baseUrl = "http://103.255.144.132:8000/cas/v1/updateChannelInfo?apikey=2cb7e3df-017f-438c-a434-ca2962e363ea";

	    private int sendPutRequest(String jsonInput) throws Exception {
	        URL url = new URL(baseUrl);
	        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
	        conn.setRequestMethod("PUT");
	        conn.setRequestProperty("Content-Type", "application/json");
	        conn.setDoOutput(true);

	        OutputStream os = conn.getOutputStream();
	        os.write(jsonInput.getBytes());
	        os.flush();
	        os.close();

	        int responseCode = conn.getResponseCode();
	        conn.disconnect();
	        return responseCode;
	    }

	    @Test(priority = 1)
	    public void testUpdateChannelName() throws Exception {
	        String json = "{"
	                + "\"channel_id\": 25,"
	                + "\"channel_name\": \"UpdatedChannel25\","
	                + "\"channel_type\": 1,"
	                + "\"status\": 1"
	                + "}";

	        int response = sendPutRequest(json);
	        assert response == 200 : "Expected 200 OK, got " + response;
	    }

	    @Test(priority = 2)
	    public void testUpdateChannelType() throws Exception {
	        String json = "{"
	                + "\"channel_id\": 25,"
	                + "\"channel_name\": \"Channel25\","
	                + "\"channel_type\": 2,"
	                + "\"status\": 1"
	                + "}";

	        int response = sendPutRequest(json);
	        assert response == 200 : "Expected 200 OK, got " + response;
	    }

	    @Test(priority = 3)
	    public void testDuplicateChannelName() throws Exception {
	        String json = "{"
	                + "\"channel_id\": 26,"  // different ID
	                + "\"channel_name\": \"Channel25\","
	                + "\"channel_type\": 1,"
	                + "\"status\": 1"
	                + "}";

	        int response = sendPutRequest(json);
	        assert response == 200 : "Expected 200 OK, got " + response;
	    }

	    @Test(priority = 4)
	    public void testUpdateChannelStatus() throws Exception {
	        String json = "{"
	                + "\"channel_id\": 25,"
	                + "\"channel_name\": \"Channel25\","
	                + "\"channel_type\": 1,"
	                + "\"status\": 0"
	                + "}";

	        int response = sendPutRequest(json);
	        assert response == 200 : "Expected 200 OK, got " + response;
	    }

	    @Test(priority = 5)
	    public void testInvalidChannelId() throws Exception {
	        String json = "{"
	                + "\"channel_id\": --,"  // invalid ID
	                + "\"channel_name\": \"Invalid Channel\","
	                + "\"channel_type\": 1,"
	                + "\"status\": 1"
	                + "}";

	        int response = sendPutRequest(json);
	        assert response != 200 : "Expected failure for invalid channel ID, got " + response;
	    }
	}
