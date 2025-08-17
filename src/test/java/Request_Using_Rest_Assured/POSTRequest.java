package Request_Using_Rest_Assured;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class POSTRequest {
	
	
	@Test
	public void postRequest(){
		POJOClassForPOST pojo = new POJOClassForPOST(20, "Krishna", "Teacher");
		
		RestAssured
		.given()
		.header("x-api-key", "reqres-free-v1")
		.baseUri("https://reqres.in/")
		.basePath("api/users")
		.contentType(ContentType.JSON)
		.body(pojo)
		.when()
			.post()
		.then()
			.statusCode(201)
			.log().all();
	}
	

}
