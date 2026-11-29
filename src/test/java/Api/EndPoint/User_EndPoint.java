package Api.EndPoint;
//userendpoints.java
//create for perform create, read, update,delete reqs.the user API

import static io.restassured.RestAssured.given;
import Api.Payload.User;
import io.restassured.http.ContentType;
import io.restassured.response.Response;


public class User_EndPoint {

	public static Response Createuser(User Payload){
		Response responce = given()
				.contentType(ContentType.JSON)
				.accept(ContentType.JSON)
				.body(Payload)
				.when()
				.post(Routes.Post_url);
		return responce;
	}
	
	public static Response Readuser(String Username){
		Response responce = 
			     given()
//				.pathParam("Username", Username)
			    .when()
				.get(Routes.Get_url);
		return responce;
	}
	
	public static Response Updateuser(String username,User Payload){
		Response responce = given()
				.contentType(ContentType.JSON)
				.accept(ContentType.JSON)
//				.auth().
				.pathParam("username", Payload)
				.body(Payload)
				.when()
				.put(Routes.Update_url);
		return responce;
	}
	
	public static Response Deleteuser(String Username){
		Response responce = given()
				.pathParam("username", Username)
				.when()
				.delete(Routes.Delete_url);
		return responce;
	}
	
}
