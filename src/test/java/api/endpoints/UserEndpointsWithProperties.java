package api.endpoints;

/*
 * This class , we are referring to the properties file
 * Using extra method getURL which is using ResourceBundle pre-defined method.
 * And Pass the URL from the created method.
 */


import api.payload.User;
import static io.restassured.RestAssured.given;

import java.util.ResourceBundle;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

//Created to perform CRUD operations for User API
public class UserEndpointsWithProperties {

	//Method created for getting URL's directly from properties file
	static ResourceBundle getURL(){
		ResourceBundle routes = ResourceBundle.getBundle("routes");		//Load the properties file
		return routes;
	}
	
	public static Response createUser(User payload){	// User is a type : object type created in UserTest
		 
		String post_url = getURL().getString("post_url");
		
		Response response = given()
		 	.contentType(ContentType.JSON)
		 	.accept(ContentType.JSON)
		 	.body(payload)
		 .when()
		 	.post(post_url);
		 
		 return response;
	}
	
	public static Response readUser(String userName) {
		
		String get_url = getURL().getString("get_url");
		
		Response response = given()
				.pathParam("username", userName)
				.accept(ContentType.JSON)
			.when()
				.get(get_url);
		
		return response;
	}
	
	
	
	public static Response updateUser(String userName, User payload) {
		
		String update_url = getURL().getString("update_url");
		
		Response response = given()
				.contentType(ContentType.JSON)
				.accept(ContentType.JSON)
				.pathParam("username", userName)
				.body(payload)
			.when()
				.put(update_url);
		return response;
	}
	
	public static Response deleteUser(String userName) {
		
		String delete_url = getURL().getString("delete_url");
		
		Response response = given()
					.pathParam("username", userName)
					.accept(ContentType.JSON)
				.when()
					.delete(delete_url);
		
		return response;
	}
	
	
	
}
