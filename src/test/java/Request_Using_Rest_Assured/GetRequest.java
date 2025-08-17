package Request_Using_Rest_Assured;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;

public class GetRequest {
	
	@Test
	public void performGetRequest(){
		given()
			.header("x-api-key", "reqres-free-v1")
			.baseUri("https://reqres.in")
			.basePath("/api/users?page=2")
			.queryParam("page", 2)
		.when()
			.get()
		.then()
			.statusCode(200)
			
			.log().all();
	}

}
