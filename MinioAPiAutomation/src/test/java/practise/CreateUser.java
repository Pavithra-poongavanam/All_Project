package practise;

import org.testng.ITestContext;
import org.testng.annotations.Test;
import org.json.JSONObject;
import static io.restassured.RestAssured.*;
import com.github.javafaker.Faker;

public class CreateUser {
	
	@Test
	 void testCreateUser(ITestContext context)
	{
		 Faker faker = new Faker();
		 
		 JSONObject data = new JSONObject();
		 
		 data.put("name",faker.name().fullName());
		 data.put("gender","Male");
		 data.put("email", faker.internet().emailAddress());
		 data.put("status","active");
		 
		 String bearerToken= "5451abbedd6606e4718e8f24ce40ac7a2a77f5162b10d04d50993d5c0fe1f19a";
		 
	int id= given()  // storing data in id
				.headers("Authorization","Bearer "+bearerToken)
				.contentType("application/json")
		 		.body(data.toString())
		 
		 .when()
		 	.post("https://gorest.co.in/public/v2/users")
		 	.jsonPath().getInt("id");
	
	System.out.println("Generated id is: "+id);
		 context.setAttribute("user_id", id);
		  
		 
		 
	}

}
