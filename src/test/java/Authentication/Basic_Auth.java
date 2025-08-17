package Authentication;

import java.util.Base64;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.matcher.ResponseAwareMatcher;
import io.restassured.response.Response;
import static org.hamcrest.Matchers.equalTo;

public class Basic_Auth {

	@Test
	public void testBasicAuth(){

		RestAssured
		.given()
			.auth().preemptive().basic("postman", "password")
			.baseUri("https://postman-echo.com")
			.basePath("/basic-auth")
			.contentType(ContentType.JSON)
		.when()
			.get()
		.then()
			.statusCode(200)
			.body("authenticated",equalTo(true))
			.log().all();
	}

	
}
