package api.test;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.UserEndPoints;
import api.endpoints.UserEndPoints2;
import api.payload.User;
import api.utilities.AllureAutomator;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class UserTests2 {

	Faker faker;
	User userPayload;
	
	public Logger logger;
	
	@BeforeClass
	public void setUp()
	{
		faker=new Faker();
		
		userPayload=new User();
		
		userPayload.setId(faker.idNumber().hashCode());
		userPayload.setUsername(faker.name().username());
		userPayload.setFirstname(faker.name().firstName());
		userPayload.setLastname(faker.name().lastName());
		userPayload.setEmail(faker.internet().safeEmailAddress());
		userPayload.setPassword(faker.internet().password(5, 10));
		userPayload.setPhone(faker.phoneNumber().cellPhone());
		
		//logs
		logger=LogManager.getLogger(this.getClass());
			
	}
	
	@Test(priority=1)
	public void testPostUser()
	{
		
		logger.info("************ Creating User ***********");
		Response response=UserEndPoints2.createUser(userPayload);
		
		   logger.debug("Response Status Code: " + response.getStatusCode());
	        logger.debug("Response Body: " + response.asString());
		
		//response.then().log().all();
		//Assert.assertEquals(response.getStatusCode(), 200);
		//Assert.assertEquals(response.getContentType(), "application/json");
		
		logger.info("************ User is Created ***********");
	}	
	
	@Test(priority=2)
	public void testGetUserByName()
	{
		logger.info("************ Reading User ***********");	
		
	Response response=UserEndPoints2.readUser(this.userPayload.getUsername());
	
	 logger.debug("Response Status Code: " + response.getStatusCode());
     logger.debug("Response Body: " + response.asString());
	//response.then().log().all();
	//Assert.assertEquals(response.getStatusCode(), 200);
	
	    logger.info("************ User Displayed ***********");
	}
	
	
	@Test(priority=3)
	
	public void testPutUserByName()
	{
		
		logger.info("************ Updating User ***********");
		//update data using payload
		userPayload.setFirstname(faker.name().firstName());
		userPayload.setLastname(faker.name().lastName());
		userPayload.setEmail(faker.internet().safeEmailAddress());
		Response response=UserEndPoints2.updateUser(this.userPayload.getUsername(), userPayload);
		//response.then().log().body();
		
		 logger.debug("Response Status Code: " + response.getStatusCode());
	        logger.debug("Response Body: " + response.asString());
		//Assert.assertEquals(response.getStatusCode(),200);
		
		logger.info("************ User Updated ***********");
		
		//Checking data after update
		
		Response responseUpdate=UserEndPoints2.readUser(this.userPayload.getUsername());
		Assert.assertEquals(responseUpdate.getStatusCode(),200);
			
	}
	
	
	@Test(priority=4)
	public void testDeleteUserByName()
	{
		
		logger.info("************ Deleting User ***********");
	Response response=UserEndPoints2.deleteUser(this.userPayload.getUsername());
	
	 logger.debug("Response Status Code: " + response.getStatusCode());
     logger.debug("Response Body: " + response.asString());
	//response.then().log().all();
	Assert.assertEquals(response.getStatusCode(), 200);
	
	logger.info("************ Delet User ***********");
	}
	
	@Test(priority=5)
	  @AfterSuite
	    public void generateReport() {

	        String reportPath = "allure-results";

	        System.out.println("Test Suite Finished. Generating Allure Report...");

	        AllureAutomator.runAllureCommand(reportPath);
	    }
	}
	

