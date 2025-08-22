package cas;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.concurrent.ThreadLocalRandom;

public class demo {

    private final String baseUrl = "http://103.255.144.132:8000/cas/v1/";
    private final String apiKey = "2cb7e3df-017f-438c-a434-ca2962e363ea";

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = baseUrl;
    }

    // Holder class for channel data
    static class ChannelData {
        int id;
        String name;
        int type;
        int status;
        String payload;

        ChannelData(int id, String name, int type, int status, String payload) {
            this.id = id;
            this.name = name;
            this.type = type;
            this.status = status;
            this.payload = payload;
        }
    }

    public ChannelData generatePayload(Integer id, String name, int channelType, int status) {
        int channelId = (id != null) ? id : ThreadLocalRandom.current().nextInt(40, 100);
        String channelName = (name != null) ? name : "channel_" +channelId;

        String payload = "{"
                + "\"channel_id\": " + channelId + ","
                + "\"channel_name\": \"" + channelName + "\","
                + "\"channel_type\": " + channelType + ","
                + "\"status\": " + status
                + "}";

        return new ChannelData(channelId, channelName, channelType, status, payload);
    }

    @Test(priority = 1)
    public void testCreateChannelWithValidData() {
        ChannelData channel = generatePayload(null, null, 0, 0);
        Response response = sendPostRequest(channel);
        Assert.assertEquals(response.statusCode(), 200);
    }

    @Test(priority = 2)
    public void testCreateChannelWithDuplicateName() {
        ChannelData channel = generatePayload(null, "channel25", 0, 0);
        Response response = sendPostRequest(channel);
        Assert.assertEquals(response.statusCode(), 200);
    }

    @Test(priority = 3)
    public void testCreateChannelWithDuplicateID() {
        ChannelData channel = generatePayload(26001, null, 0, 0);
        Response response = sendPostRequest(channel);
        Assert.assertEquals(response.statusCode(), 500);
    }

    @Test(priority = 4)
    public void testCreateChannelWithEmptyChannelName() {
        int id = ThreadLocalRandom.current().nextInt(10000, 99999);
        String payload = "{"
                + "\"channel_id\": " + id + ","
                + "\"channel_name\": \"\","
                + "\"channel_type\": 0,"
                + "\"status\": 0"
                + "}";

        System.out.println("Sending channel_id: " + id + ", channel_name: (empty), channel_type: 0, status: 0");

        Response response = sendRawPostRequest(payload);
        Assert.assertEquals(response.statusCode(), 200);
    }

    @Test(priority = 5)
    public void testCreateChannelWithEmptyChannelId() {
        String payload = "{"
                + "\"channel_name\": \"channel_invalid\","
                + "\"channel_type\": 0,"
                + "\"status\": 0"
                + "}";

        System.out.println("Sending channel_id: (missing), channel_name: channel_invalid, channel_type: 0, status: 0");

        Response response = sendRawPostRequest(payload);
        Assert.assertEquals(response.statusCode(), 400);
    }

    @Test(priority = 6)
    public void testCreateChannelWithStatus1() {
        ChannelData channel = generatePayload(null, null, 0, 1);
        Response response = sendPostRequest(channel);
        Assert.assertEquals(response.statusCode(), 200);
    }

    @Test(priority = 7)
    public void testCreateChannelWithChannelType0() {
        ChannelData channel = generatePayload(null, null, 0, 0);
        Response response = sendPostRequest(channel);
        Assert.assertEquals(response.statusCode(), 200);
    }

    private Response sendPostRequest(ChannelData channel) {
        System.out.println("Sending -> channel_id: " + channel.id +
                ", channel_name: " + channel.name +
                ", channel_type: " + channel.type +
                ", status: " + channel.status);

        Response response = RestAssured
                .given()
                .queryParam("apikey", apiKey)
                .contentType(ContentType.JSON)
                .body(channel.payload)
                .when()
                .post("createChannelInfo")
                .then()
                .extract().response();

        System.out.println("Status Code: " + response.statusCode());
        System.out.println("Response Body: " + response.getBody().asString());
        return response;
    }

    private Response sendRawPostRequest(String payload) {
        Response response = RestAssured
                .given()
                .queryParam("apikey", apiKey)
                .contentType(ContentType.JSON)
                .body(payload)
                .when()
                .post("createChannelInfo")
                .then()
                .extract().response();

        System.out.println("Status Code: " + response.statusCode());
        System.out.println("Response Body: " + response.getBody().asString());
        return response;
    }
}
