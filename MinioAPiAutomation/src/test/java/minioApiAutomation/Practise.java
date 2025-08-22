package minioApiAutomation;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import static org.junit.Assert.assertThat;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

import org.testng.annotations.Test;

import io.restassured.response.Response;

public class Practise {
	
	//Schema Validators
	
	@Test(priority=1)
	void mockApiValidSchema()
	{
		given().contentType("application/json")
		.when().get("https://mocki.io/v1/9cffdbb8-e5fa-4608-8fe3-b7273770e441")
		.then().log().all()
		.statusCode(200)
		.assertThat()
		.body(matchesJsonSchemaInClasspath("pracise_schema.json"));
		}
	@Test
	public void checkIfSchemaExists() {
	    InputStream schemaStream = getClass().getClassLoader().getResourceAsStream("pracise_schema.json");
	    System.out.println(schemaStream != null ? "Schema found!" : "Schema NOT found!");
	}

//Data Driven Testing
	
	@DataProvider(name= "bucketData")
	public Object[][] BucketdataProvider()
	{	
		return new Object[][] {
			{"bucket101",2,"GB","private"},
			{"bucket102",3,"TB","public"},
			{"bucket103",4,"MB","private"}
		};
	}
	@Test(dataProvider="bucketData",priority=1)
	public void cretaebucketwithData(String bucketid, int size, String unit, String policy)
	{
		Map<String, Object> requestBody= new HashMap<>();
		requestBody.put("bucket_id", bucketid);
		requestBody.put("storage_size", size);
		requestBody.put("storage_unit", unit);
		requestBody.put("access_policy", policy);

		given()
		.body(requestBody)
		.contentType("application/json")
		.headers("x-api-key","0987654321")
		.when()
			.post("http://206.1.11.143:9096/ds3m/v1.0/buckets")
		.then()
			.log().all()
			.statusCode(200);									
	}

	//Chanining
}




