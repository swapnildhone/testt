package Api.EndPoint;
/*Swagger URI --> https://petstore.swagger.lo
Create user(Post):https://petstore.swagger-10/v2/user
Get user (Get): https://petstore.swagger.io/42/user/(username) 
Update user (Put): https://petstore.swagger.io/v2/user/(username) 
Delete user (Delete): https://petstore.swagger.io/v2/user/{username)
*/
public class Routes {// maintaian only urls.
	
//	public static String Base_url="https://reqres.in/api/";
	public static String Base_url="http://localhost:9091/";
//	
	//https://petstore.swagger.io/v2/user/String
	//user module
	
	/*
	 * public static String Post_url=Base_url +"user/"; public static String
	 * Get_url=Base_url +"user/Username"; public static String Update_url=Base_url
	 * +"user/(username)"; public static String Delete_url=Base_url
	 * +"user/(username)";
	 */
	public static String Post_url=Base_url +"student/";
	public static String Get_url=Base_url +"students";
	public static String Update_url=Base_url +"user/(username)";
	public static String Delete_url=Base_url +"user/(username)";
	
	//Store Module
	//Here you will create store module url's
	//pet Module
	////Here you will create pet module url's

}
