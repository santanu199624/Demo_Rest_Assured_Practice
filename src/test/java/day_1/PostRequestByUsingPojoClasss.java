package day_1;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;



public class PostRequestByUsingPojoClasss {
	
	@Test
	public void testPostUsingPojoClass(){
		PosjoPostRequest pojoData = new PosjoPostRequest();
		
		pojoData.setName("Tony");
		pojoData.setLocation("New York");
		pojoData.setPhoneNumber("123456");
		
		String coursesArr[] = {"c", "c++"};
		pojoData.setCourses(coursesArr);
		
		given()
			.header("x-api-key", "reqres-free-v1")
			.contentType("application/json")
			.body(pojoData)
		.when()
			.post("https://reqres.in/api/users")
		.then()
			.statusCode(201)
			.log().all();
		
	}

}
