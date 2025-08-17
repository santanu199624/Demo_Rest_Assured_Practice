package day_1;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import java.util.HashMap;

import org.testng.annotations.Test;



public class HTTPRequest {
	
	int id;
	
	// Get users
	
	@Test(priority = 1)
	public void getUsers(){
		given().header("x-api-key", "reqres-free-v1")
		
		.when()
			.get("https://reqres.in/api/users?page=2")
		
		.then()
			.statusCode(200)
			.body("page", equalTo(2))
			.log().all();
		
	}
	
	// Post user
	@Test(priority = 2)
	public void createUser() {
		
		HashMap data = new HashMap();
		data.put("name", "Tony");
		data.put("job", "Super Human");
		
		id = given().header("x-api-key", "reqres-free-v1")
			.contentType("application/json")
			.body(data)
			
		.when()
			.post("https://reqres.in/api/users")
			.jsonPath().getInt("id");
			
//		.then()
//			.statusCode(201)
//			.log().all();
	}
	
	// Update user
	@Test(priority = 3, dependsOnMethods = {"createUser"})
	public void updateUser(){
		HashMap data = new HashMap();
		data.put("name", "Tony");
		data.put("job", "Team Lead");
		
		given().header("x-api-key", "reqres-free-v1")
			.contentType("application/json")
			.body(data)
			
		.when()
			.put("https://reqres.in/api/users/"+id)
			
		.then()
			.statusCode(200)
			.log().all();
		
		
	}

}
