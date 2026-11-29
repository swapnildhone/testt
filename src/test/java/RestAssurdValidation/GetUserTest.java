package RestAssurdValidation;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
import io.restassured.response.Response;

import org.testng.annotations.Test;

public class GetUserTest {
	
	/*
	 * 1. Status code 2. Response body 3. JSON fields 4. Response headers 5.
	 * Response time 6. Schema 7. Authentication/authorization 8. Error messages 9.
	 * Database changes 10. Request/response data
	 */

    @Test
    public void getUsers() {
        given()
            .baseUri("https://reqres.in")
        .when()
            .get("/api/users/2")
        .then()
            .statusCode(200)
            .body("data.id", equalTo(2))
            .body("data.email", containsString("@"));
    }
    
    @Test
    public void createUser() {
		/*
		 * String requestBody = "{" + "\"name\": \"Swapnil\"," +
		 * "\"job\": \"QA Automation Engineer\"" + "}";
		 */
    	
//    	String requestBody = """{
//    		        'name': 'John',
//    		        'email': 'john@example.com',
//    		        'age': '30',
//    		        'job':'QA Automation Engineer'
//    		    }""";
    	
        given()
            .baseUri("https://reqres.in")
            .contentType("application/json")
            .body("")
        .when()
            .post("/api/users")
        .then()
            .statusCode(201)
            .body("name", equalTo("Swapnil"))
            .body("job", equalTo("QA Automation Engineer"));
    }
    
    @Test
    public void getUser() {
//    	String a="Selenium";
//    	int size=a.length();

        Response response =
            given()
                .baseUri("https://reqres.in")
            .when()
                .get("/api/users/2");

        System.out.println(response.asPrettyString());

        System.out.println("Status Code: "
                + response.getStatusCode());

        System.out.println("User ID: "
                + response.jsonPath().getInt("data.id"));

        response.then()
                .statusCode(200);
    }
}
