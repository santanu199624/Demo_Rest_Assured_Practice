package Authentication;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import static org.hamcrest.Matchers.equalTo;

public class Digest_Auth {
	
	@Test
	public void testDigestAuth(){
		RestAssured
		.given()
			.auth().digest("postman", "password")
			.baseUri("https://postman-echo.com")
			.basePath("/basic-auth")
			.contentType(ContentType.JSON)
		.when()
			.get()
		.then()
			.statusCode(200)
			.body("authenticated", equalTo(true))
			.log().all();
	}

}
