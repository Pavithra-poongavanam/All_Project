package minioApiAutomation;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

import java.util.HashMap;
import java.util.Map;

import org.testng.annotations.Test;

import io.restassured.response.Response;


public class CreateBucketTestng {
	
	/*
	@Test(priority=1)
	
	void getBucketDetails()
	{
		given().header("x-api-key","0987654321")
		
		
		.when().get("http://206.1.11.143:9096/ds3m/v1.0/buckets/loki-3122")
		
		.then().statusCode(200)
		.log().all();
		
	}
	*/

	
	@Test(priority=2)
	void create()
	{
		Map<String,Object> data= new HashMap<>();
		data.put("bucket_id","test2");
		data.put("storage_size",2);
		data.put("storage_unit","TB");
		data.put("access_policy","private");
		given()
		.header("x-api-key","0987654321")
		.contentType("application/json")
		.body(data)
		
		.when().post("http://206.1.11.143:9096/ds3m/v1.0/buckets")
				
		.then().statusCode(200).log().all();
	}
	
/*	
	//@Test(priority=3)
	void EditBucket()
	{
		HashMap data = new HashMap();
		data.put("bucket_id", "test1");
		data.put("storage_size", 3);
		data.put("storage_size", "TB");
		data.put("access_policy", "private");
		given().header("x-api-key","0987654321")
				.contentType("appication/json")
				.body(data)
			.when().put("http://206.1.11.143:9096/ds3m/v1.0/buckets")
			.then().statusCode(200).log().all();
			
		
		
	}


	
	@Test(priority= 1)
	void getBucketDetails()
	{
		Response response = given()
			.header("x-api-key","0987654321")
			.contentType("application/json")
		
		.when().get("http://206.1.11.143:9096/ds3m/v1.0/buckets/hello");
		
		
		System.out.println("Status code:" + response.getStatusCode());
		System.out.println("Response body:" + response.getBody().asPrettyString());
		String bucketid= response.jsonPath().getString("bucket_id");
		System.out.println("Bucket ID:" + bucketid);
		 	}
		*/
	
	/*
	@Test(priority=2)
	void CreateBucket()
	{
		Map<String, Object> requestBody = new HashMap<>();
		requestBody.put("bucket_id", "test3");
		requestBody.put("storage_size", 2);
		requestBody.put("storage_unit", "TB");
		requestBody.put("access_policy", "public");
		
	
		given().header("x-api-key","0987654321")
		.body(requestBody)
		.contentType("application/json")
		.when().post("http://206.1.11.143:9096/ds3m/v1.0/buckets")
		.then().log().all().statusCode(200);
	}

	
	String bucketid = "test2";
	@Test(priority=1)
	void createBucket()
	{
		Map <String, Object> requestBody= new HashMap<>();
		requestBody.put("bucket_id", bucketid);
		requestBody.put("storage_size", 2);
		requestBody.put("storage_unit", "TB");
		requestBody.put("access_policy", "public");
		
		given().contentType("application/json").body(requestBody).header("x-api-key","0987654321")
		.when().post("http://206.1.11.143:9096/ds3m/v1.0/buckets")
		.then().log().all().statusCode(200);
	}
	
	@Test(priority= 2)
	void getBucketDetails()
	{
		given().header("x-api-key","0987654321").contentType("application/json")
		.when().get("http://206.1.11.143:9096/ds3m/v1.0/buckets/" + bucketid)
		.then().log().all();
	}
	
	@Test(priority=3)
	void DeleteBucket()
	{
		Map <String,Object> requestBody= new HashMap<>();
		requestBody.put("bucket_id", bucketid);
		
		given().contentType("application/json")
		.header("x-api-key","0987654321")
		.body(requestBody)
		.when().delete("http://206.1.11.143:9096/ds3m/v1.0/buckets")
		.then().log().all()
		.statusCode(202);
	}
	
	
	@Test(priority=4)
	void EditBucket()
	{
		Map<String, Object>requestBody= new HashMap<>();
		requestBody.put("bucket_id", bucketid);
		requestBody.put("storage_size",3);
		requestBody.put("storage_unit","GB");
		requestBody.put("access_policy", "private");
		given().contentType("application/json")
		.headers("x-api-key","0987654321").body(requestBody)
		.when().put("http://206.1.11.143:9096/ds3m/v1.0/buckets")
		.then().log().all().statusCode(200);
	}
	
	
	@Test(priority=1)
	void Schemavalidation()
	{
		given().headers("x-api-key","0987654321")
		
		.when().get("http://206.1.11.143:9096/ds3m/v1.0/buckets/hello")
		.then()
		.assertThat().body(matchesJsonSchemaInClasspath("bucket_schema.json"))
		.log().all();
	}
	
	
*/	
			
	
		
	
	
		
	
}
