package api.endpoints;

import static io.restassured.RestAssured.given;

import api.payload.User;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

//UserEndPoints.java
//Created for to perform Create, Read, Update, Delete requests to the user API's.


public class UserEndPoints {

	
	public static Response createUser(User payload)
	{
		
		Response respose=given()
		.contentType(ContentType.JSON)
		.accept(ContentType.JSON)
		.body(payload)
		
		
		.when()
		.post(Routes.post_url);
		
		return respose;
	}
	
	
	public static Response readUser(String userName)
	{
	Response respose=given()
			.pathParam("username",userName)
	
			.when()
			.get(Routes.get_url);
			return respose;

	
	}
	
	
	public static Response updateUser(String userName, User payload)
	{
		
		Response respose=given()
		.contentType(ContentType.JSON)
		.accept(ContentType.JSON)
		.pathParam("username", userName)
		.body(payload)
		
		
		.when()
		.put(Routes.put_url);
		
		return respose;
	}
	
	
	public static Response deleteUser(String userName)
	{
	Response respose=given()
			.pathParam("username",userName)
			
			.when()
			.delete(Routes.delete_url);
			
			return respose;

	
	}
	
	
	
}
