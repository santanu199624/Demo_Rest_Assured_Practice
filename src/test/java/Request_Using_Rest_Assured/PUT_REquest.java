package Request_Using_Rest_Assured;

import java.util.HashMap;
import java.util.Map;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class PUT_REquest {

	public static void main(String[] args) {
		
		Map<String, String> requestBody = new HashMap<String, String>();
		requestBody.put("name", "Tony");
		requestBody.put("Job", "Super Human");
		
		RestAssured
		.given()
			.header("x-api-key", "reqres-free-v1")
			.baseUri("https://reqres.in/")
			.basePath("api/users/2")
			.contentType(ContentType.JSON)
			.body(requestBody)
		.when()
			.put()
		.then()
			.statusCode(200)
			.log()
			.all();

	}

}
