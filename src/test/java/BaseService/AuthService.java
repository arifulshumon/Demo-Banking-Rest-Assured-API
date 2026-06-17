package BaseService;

import Models.request.LoginRequest;
import io.restassured.response.Response;

public class AuthService extends BaseService {

	private static final String Base_Path = "/api/auth/";
	
	public Response login(LoginRequest payload) {
		return postRequest(payload,Base_Path+ "login");
	}
	
			
}