package api.endpoints;


import api.payload.User;
import static io.restassured.RestAssured.given;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

//Created to perform CRUD operations for User API
public class UserEndpointsWithRoutes {

	
	public static Response createUser(User payload){	// User is a type : object type created in UserTest
		Response response = given()
		 	.contentType(ContentType.JSON)
		 	.accept(ContentType.JSON)
		 	.body(payload)
		 .when()
		 	.post(Routes.post_url);
		 
		 return response;
	}
	
	public static Response readUser(String userName) {
		Response response = given()
				.pathParam("username", userName)
				.accept(ContentType.JSON)
			.when()
				.get(Routes.get_url);
		
		return response;
	}
	
	
	
	public static Response updateUser(String userName, User payload) {
		Response response = given()
				.contentType(ContentType.JSON)
				.accept(ContentType.JSON)
				.pathParam("username", userName)
				.body(payload)
			.when()
				.put(Routes.update_url);
		return response;
	}
	
	public static Response deleteUser(String userName) {
		Response response = given()
					.pathParam("username", userName)
					.accept(ContentType.JSON)
				.when()
					.delete(Routes.delete_url);
		
		return response;
	}
	
	
	
}
