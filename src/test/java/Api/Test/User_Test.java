package Api.Test;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import com.github.javafaker.Faker;
import Api.EndPoint.User_EndPoint;
import Api.Payload.User;
import io.restassured.response.Response;

public class User_Test {
	Faker faker;
	User userpayload;

	@BeforeClass
	public void setupData() {
		faker=new Faker();
		userpayload=new User();
		userpayload.setId(faker.idNumber().hashCode());
		userpayload.setUsername(faker.name().username());
		userpayload.setFirstname(faker.name().firstName());
		userpayload.setLastname(faker.name().lastName());
		userpayload.setEmail(faker.internet().safeEmailAddress());
		userpayload.setPassword(faker.internet().password(5, 10));
		userpayload.setPhone(faker.phoneNumber().cellPhone()); 
	}
	
	@Test(priority = 1)
	public void testPostUser() {
		Response responce=User_EndPoint.Createuser(userpayload);
		responce.then().log().all();
		Assert.assertEquals(responce.getStatusCode(),201);
		System.out.println("user payloadm ---"+userpayload);
	}
	
	@Test(priority = 2)
	public void testGetUserByname() {
		Response responce = User_EndPoint.Readuser(userpayload.getUsername());
		responce.then().log().all();
		Assert.assertEquals(responce.getStatusCode(), 200);
	}
	
	@Test(priority = 3)
	public void testupdateUserByname() {
		//update data using payload
		userpayload.setFirstname(faker.name().firstName());
		userpayload.setLastname(faker.name().lastName());
		userpayload.setEmail(faker.internet().safeEmailAddress());
		Response responce = User_EndPoint.Updateuser(this.userpayload.getUsername(),userpayload);
		responce.then().log().body();
		responce.prettyPrint();
		Assert.assertEquals(responce.getStatusCode(), 200);

		//Caking data after updation
		Response responceAfterupdate = User_EndPoint.Readuser(this.userpayload.getUsername());
		Assert.assertEquals(responceAfterupdate.getStatusCode(), 200);
	}
	
	@Test(priority = 4)
	public void testDeleteUserByName() {
		Response responce = User_EndPoint.Deleteuser(this.userpayload.getUsername());
		Assert.assertEquals(responce.getStatusCode(), 200);
	}

}
