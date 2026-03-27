package api.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import api.endpoints.UserEndPoints;
import api.payload.User;
import api.utilities.DataProviders;
import io.restassured.response.Response;

public class DDTests {

    
    @Test(priority=1, dataProvider="Data", dataProviderClass=DataProviders.class)
    public void testPostuser(String userID, String userName, String FirstName,
                             String LastName, String Email, String Password, String ph)
    {

        User userPayload = new User();

        userPayload.setId((int) Double.parseDouble(userID));
        userPayload.setUsername(userName);
        userPayload.setFirstname(FirstName);
        userPayload.setLastname(LastName);
        userPayload.setEmail(Email);
        userPayload.setPassword(Password);
        userPayload.setPhone(ph);

        Response response = UserEndPoints.createUser(userPayload);
        Assert.assertEquals(response.getStatusCode(), 200);
    }
    
    @Test(priority=2, dataProvider="UserNames", dataProviderClass=DataProviders.class)

    public void testDeleteUserByName(String userName)
    {
    	Response response=UserEndPoints.deleteUser(userName);
    	
    	Assert.assertEquals(response.getStatusCode(),200);
    	
    }
    
    
    
        
    }
