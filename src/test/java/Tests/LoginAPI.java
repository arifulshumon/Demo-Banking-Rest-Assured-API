package Tests;

import org.testng.annotations.Test;

import BaseService.AuthService;
import Models.request.LoginRequest;
import io.restassured.response.Response;


//import io.restassured.RestAssured;


public class LoginAPI {
	
	
	@Test(description = "Verify Login API is working...")
	public void LoginTest() {
		LoginRequest loginRequest = new LoginRequest("uday1234", "uday12345");
		AuthService authService = new AuthService();
		Response response= authService.login(loginRequest);
		
		System.out.println(response.asPrettyString());
		
		
		
		
	}

}
