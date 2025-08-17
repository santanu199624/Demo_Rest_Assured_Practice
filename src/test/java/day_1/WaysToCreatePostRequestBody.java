package day_1;

import java.util.HashMap;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import org.testng.annotations.Test;

public class WaysToCreatePostRequestBody {
	
	int id;
	// Post request by using hasmap
	@Test(priority = 1)
	public void testPostUsingHashMap() {
		
		/*{
		    "name": "morpheus",
		    "job": "leader"
		}*/
		
		HashMap data = new HashMap();
		data.put("name", "Tony");
		data.put("location", "Kolkata");
		data.put("phone number", "123456");
		
		String courseArray[] = {"c", "c++"};
		data.put("course", courseArray);
		
		
		id = given()
			.header("x-api-key", "reqres-free-v1")
			.contentType("application/json")
			.body(data)
		
		.when()
			.post("https://reqres.in/api/users")
			.jsonPath().getInt("id");
		
//		.then()
//			.statusCode(201)
//			.log().all();
	}
	
	@Test(priority = 2)
	public void deleteTestPostData() {
		given().header("x-api-key", "reqres-free-v1")
		
		.when()
			.delete("https://reqres.in/api/users/"+id)
		
		.then()
			.statusCode(204)
			.log().all();
	}

}
