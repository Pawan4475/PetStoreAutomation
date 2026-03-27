package api.steps;

import api.endpoints.UserEndPoints;
import api.payload.User;
import io.qameta.allure.Step;
import io.restassured.response.Response;

public class UserSteps {
	@Step("Create user API call")
	public Response createUserStep(User userPayload) {
	    return UserEndPoints.createUser(userPayload);
	}
}
