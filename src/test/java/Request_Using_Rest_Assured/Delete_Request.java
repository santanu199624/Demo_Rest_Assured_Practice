package Request_Using_Rest_Assured;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class Delete_Request {
	public static void main(String[] args) {
		// https://reqres.in/api/users/2
		RestAssured
		.given()
			.header("x-api-key", "reqres-free-v1")
			.baseUri("https://reqres.in")
			.basePath("/api/users/2")
			.contentType(ContentType.JSON)
		.when()
			.delete()
		.then()
			.statusCode(204)
			.log().all();
	}
}
