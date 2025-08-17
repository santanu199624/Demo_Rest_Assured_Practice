package PathAndQueryParam;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;

public class Class1 {
	
	@Test
	public void testQueryAndPathParam(){
		given()
			.header("x-api-key", "reqres-free-v1")
			.pathParam("myPath", "users")
			.queryParam("page", 2)
			.queryParam("id", 5)
		.when()
			.get("https://reqres.in/api/{myPath}")
			
		.then()
			.statusCode(200)
			.log().all();
		
	}

}
