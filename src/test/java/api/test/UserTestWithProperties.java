package api.test;


import org.testng.annotations.Test;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;

import com.github.javafaker.Faker;

import api.endpoints.UserEndpointsWithProperties;
import api.payload.User;
import io.restassured.response.Response;

public class UserTestWithProperties {

	Faker faker;
	User userPayload;
	
	@BeforeClass
	public void setUp(){
		
		faker = new Faker();
		userPayload = new User();			// Object created for calling the methods of User POJO class
		
		userPayload.setId(faker.idNumber().hashCode());		//generating random id numbers
		userPayload.setUsername(faker.name().username() + System.currentTimeMillis());
		userPayload.setFirstName(faker.name().firstName());
		userPayload.setLastName(faker.name().lastName());
		userPayload.setEmail(faker.internet().safeEmailAddress());
		userPayload.setPassword(faker.internet().password(5,10));
		userPayload.setPhone(faker.phoneNumber().cellPhone());
	}
	
	
	@Test(priority =1)
	public void testPostUserDetails() throws InterruptedException {
		//userPayload is a object created in this class: UserTest; inside setUp method
		//which is passed inside the createUser method of UserEndPoints; called directly by static method
		//object (userPayload) passed inside the same, to generate a create user API
		Response response = UserEndpointsWithProperties.createUser(userPayload);
		Thread.sleep(1000);
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(), 200);
		
	}
	
	@Test(priority=2, dependsOnMethods= {"testPostUserDetails"})
	public void testGetUserDetails() throws InterruptedException {
		int retries = 3;
	    Response response = null;

	    for(int i=0; i<retries; i++) {
	        response = UserEndpointsWithProperties.readUser(userPayload.getUsername());
	        if(response.getStatusCode() == 200) break;
	        Thread.sleep(500); // wait 0.5 seconds before retry
	    }
		
		Assert.assertEquals(response.getStatusCode(), 200);
		
	}
	
	@Test(priority=3, dependsOnMethods={"testGetUserDetails"})
	public void testUpdateUserDetails() {
		userPayload.setFirstName(faker.name().firstName());
		userPayload.setPassword(faker.internet().password());
		userPayload.setPhone(faker.phoneNumber().cellPhone());
		
		//Static methods: so directly can be called (UserEndpoints)
		//userPayload.getUsername() : object will call the getUsername method from User class
		Response response = UserEndpointsWithProperties.updateUser(userPayload.getUsername(), userPayload);
		response.then().log().all();
		Assert.assertEquals(response.getStatusCode(), 200);
		
		//Checking data after updating
		Response reponseAfterUpdate = UserEndpointsWithProperties.readUser(userPayload.getUsername());
		reponseAfterUpdate.then().log().all();
		Assert.assertEquals(reponseAfterUpdate.getStatusCode(), 200);
	}
	
	@Test(priority=4, dependsOnMethods= {"testUpdateUserDetails"})
	public void deleteUserDetails()	{
		
		Response response = UserEndpointsWithProperties.deleteUser(userPayload.getUsername());
		//Logging is not required because delete just needs the status , not any content returned.
		Assert.assertTrue(response.getStatusCode()==200 || response.getStatusCode()==404);
	}
}