package BaseService;

import static io.restassured.RestAssured.*;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class BaseService { // wrapper for rest Assured
	//Base URI
	//creating the request
	// handling the response
	
	private static final String BASE_URL ="http://64.227.160.186:8080";
	private RequestSpecification requestSpecification;
	
	
	
	public  BaseService() {
		requestSpecification =given().baseUri(BASE_URL);
		
	}
	
	protected  Response postRequest(Object payload, String endPoint) {
		return requestSpecification.contentType(ContentType.JSON).body(payload).post(endPoint);
		 
	}
	
	protected Response postRequest(String baseUrl, Object payload, String endpoint) {
		return requestSpecification.baseUri(baseUrl).contentType(ContentType.JSON).body(payload).post(endpoint);
	}
	
	
	

	
	
	

}
