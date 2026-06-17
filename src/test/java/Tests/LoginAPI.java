package Tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import BaseService.AuthService;
import Models.request.LoginRequest;
import Models.response.LoginResponse;
import io.restassured.response.Response;


//import io.restassured.RestAssured;


public class LoginAPI {
	
	
	@Test(description = "Verify Login API is working...")
	public void LoginTest() {
		LoginRequest loginRequest = new LoginRequest("uday1234", "uday12345");
		AuthService authService = new AuthService();
		Response response= authService.login(loginRequest);
		LoginResponse loginResponse= response.as(LoginResponse.class);
		
		
		System.out.println(response.asPrettyString());
		System.out.println(loginResponse.getToken());
		System.out.println(loginResponse.getEmail());
		System.out.println(loginResponse.getId());
		System.out.println(loginResponse.getType());
		System.out.println(loginResponse.getRoles());
		
		Assert.assertTrue(loginResponse.getToken() != null);
		Assert.assertEquals(loginResponse.getEmail(), "rahul.sharma03@gmail.com");
		Assert.assertEquals(loginResponse.getId(), 1);
		
		
		
		
	}

}
