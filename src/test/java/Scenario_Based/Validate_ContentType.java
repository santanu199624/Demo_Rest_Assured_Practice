package Scenario_Based;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class Validate_ContentType {
	//https://reqres.in/api/users?page=2
	
	@Test
	public void validateContentType(){
		RestAssured
		.given()
			.header("x-api-key", "reqres-free-v1")
			.baseUri("https://reqres.in/")
			.basePath("api/users?page=2")
		.when()
			.get()
		.then()
			.statusCode(200)
			.contentType("application/json; charset=utf-8")
			.log().all();
	}

}
