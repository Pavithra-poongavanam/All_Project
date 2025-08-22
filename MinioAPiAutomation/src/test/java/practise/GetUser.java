package practise;
import org.testng.ITestContext;
import org.testng.annotations.Test;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;


public class GetUser {

	
	@Test
	void TestgetUser(ITestContext Context)
	{
		int id= (int)Context.getAttribute("user_id");		//this should come from createUser
		String bearerToken= "5451abbedd6606e4718e8f24ce40ac7a2a77f5162b10d04d50993d5c0fe1f19a";
		
		Response res= given()
			.headers("Authorization","Bearer " +bearerToken)
			//  .contentType("application/json")
			.pathParam("id",id)		
		.when()
			.get("https://gorest.co.in/public/v2/users/{id}");
		
		System.out.println("Response Body:" +res.getBody().asPrettyString() );
		res.then().statusCode(200);
		
		
	}
	
}
