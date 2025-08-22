package practise;

import org.testng.annotations.Test;
import org.json.JSONObject;
import org.testng.ITestContext;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class UpdateUser {

    @Test
    void Updateuser(ITestContext context) {
        int id = (int) context.getAttribute("user_id");
        String BearerToken = "5451abbedd6606e4718e8f24ce40ac7a2a77f5162b10d04d50993d5c0fe1f19a";

        JSONObject updateduser = new JSONObject();
        updateduser.put("name", "Pavithra");
        updateduser.put("email", "paksdh@mail.com");
        updateduser.put("status", "active");
        updateduser.put("gender","female");
        
        Response res = given()
                .headers("Authorization", "Bearer " + BearerToken)
                .contentType("application/json")
                .body(updateduser.toString())
                .pathParam("id", id) 
        .when()
                .put("https://gorest.co.in/public/v2/users/{id}");

        System.out.println("Updated user data:\n" + res.getBody().asPrettyString());
        res.then().statusCode(200);
    }
}
