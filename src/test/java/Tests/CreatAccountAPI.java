package Tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import BaseService.AuthService;
import Models.request.SignupRequest;
import io.restassured.response.Response;

public class CreatAccountAPI {
	
	@Test(description = "Verify Login API is working...")
	
	public void createAccountTest() {
	SignupRequest signUpRequest	= new SignupRequest.Builder()
		.Username("Arif")
		.Password("arif1234")
		.Email("arif@yopmail.com")
		.FirstName("Arif")
		.LastName("Shumon")
		.PhoneNumber("7777777776")
		.build();
		AuthService authservice = new AuthService();
		Response response = authservice.signup(signUpRequest);
		System.out.println(response.asPrettyString());
		
		Assert.assertEquals(response.getStatusCode(), 200);
		
		Assert.assertEquals(response.asPrettyString(), "User registered successfully!");
	}

}
