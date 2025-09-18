package api.endpoints;


import org.testng.annotations.Test;

import api.payloads.userPOJO;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.util.Map;
import java.util.Set;

public class UserEndPoints {
	
	public static Response createUser(userPOJO payload) {
		
		Response res=given()
		.accept(ContentType.JSON)
		.contentType(ContentType.JSON)
		.body(payload)
	    .when()
	    .post(Routes.post_url);
		
		return res;
	}
	
public static Response GetUser(String userName) {
		
		Response res=given()
		.pathParam("userName", userName)
	    .when()
	    .get(Routes.get_url);
		
		return res;
	}

public static Response updateUser(userPOJO payload,String userName) {
	
	Response res=given()
	.accept(ContentType.JSON)
	.contentType(ContentType.JSON)
	.pathParam("userName", userName)
	.body(payload)
    .when()
    .put(Routes.update_url);
	
	return res;
}
public static Response deleteUser(String userName) {
	
	Response res=given()
	.pathParam("userName", userName)
    .when()
    .delete(Routes.delete_url);
	
	return res;
}

}
