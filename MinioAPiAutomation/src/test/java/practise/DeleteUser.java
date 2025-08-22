package practise;
import org.testng.annotations.*;
import org.testng.ITestContext;
import org.json.JSONObject;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;

public class DeleteUser {

	@Test
	void deleteuser(ITestContext context)
	{
		int id =(int)context.getAttribute("user_id");
		
		String BearerToken= "5451abbedd6606e4718e8f24ce40ac7a2a77f5162b10d04d50993d5c0fe1f19a";
	Response res=	given()
			.headers("Authorization", "Bearer "+BearerToken)
			.contentType("application/json")
			.pathParam("id",id)
		.when()
			.delete("https://gorest.co.in/public/v2/users/{id}");
		System.out.println("Deleted user"+res.getBody().asString());
	}
}
