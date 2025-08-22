package minioApiAutomation;


import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.http.ContentType;

public class CreateBucket{

    public static void main(String[] args) {

        String url = "http://206.1.11.143:9096/ds3m/v1.0/buckets";

        String requestBody = "{\n" +
                "  \"bucket_id\": \"test1\",\n" +
                "  \"storage_size\": 2,\n" +
                "  \"storage_unit\": \"TB\",\n" +
                "  \"access_policy\": \"private\"\n" +
                "}";

        Response response = RestAssured
            .given()
                .log().all()
                .header("x-api-key", "0987654321")
                .contentType(ContentType.JSON)
                .body(requestBody)
               
            .when()
                .post(url);
        

        System.out.println("Status Code: " + response.statusCode());
        System.out.println("Response Body:\n" + response.asString());
    }
}
