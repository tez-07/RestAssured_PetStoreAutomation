package api.test;

import org.testng.annotations.Test;
import org.testng.Assert;
import api.endpoints.UserEndpointsWithProperties;
import api.payload.User;
import api.utilities.DataProviders;
import io.restassured.response.Response;

public class DataDrivenTest {
	
	@Test(priority=1, dataProvider = "Data", dataProviderClass = DataProviders.class)
	public void testPostUserDetails(String userID, String userName, String firstName, String lastName, String email, String password, String phone) {
		
		User userPayload = new User();
		
		userPayload.setId(Integer.parseInt(userID));
		userPayload.setUsername(userName);
		userPayload.setFirstName(firstName);
		userPayload.setLastName(lastName);
		userPayload.setEmail(email);
		userPayload.setPassword(password);
		userPayload.setPhone(phone);
		
		
		Response response = UserEndpointsWithProperties.createUser(userPayload);
		Assert.assertEquals(response.getStatusCode(), 200);
	}
	
	@Test(priority=2, dataProvider="UserNames", dataProviderClass = DataProviders.class, dependsOnMethods = {"testPostUserDetails"})
	public void testDeleteUserDetails(String username) {
		
		Response response = UserEndpointsWithProperties.deleteUser(username);
		Assert.assertEquals(response.getStatusCode(), 200);
	}
}
	