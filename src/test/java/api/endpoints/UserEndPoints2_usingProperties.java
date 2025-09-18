package api.endpoints;


import org.testng.annotations.Test;

import api.payloads.userPOJO;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.util.Map;
import java.util.ResourceBundle;
import java.util.Set;

public class UserEndPoints2_usingProperties {
	
	
	static ResourceBundle getURL() {
		ResourceBundle routes=ResourceBundle.getBundle("routes");
		return routes;
	}
	
	public static Response createUser(userPOJO payload) {
		
		String posturl=getURL().getString("post_url");
		
		Response res=given()
		.accept(ContentType.JSON)
		.contentType(ContentType.JSON)
		.body(payload)
	    .when()
	    .post(posturl);
		
		return res;
	}
	
public static Response GetUser(String userName) {
	String geturl=getURL().getString("get_url");
		Response res=given()
		.pathParam("userName", userName)
	    .when()
	    .get(geturl);
		
		return res;
	}

public static Response updateUser(userPOJO payload,String userName) {
	String updateurl=getURL().getString("update_url");
	Response res=given()
	.accept(ContentType.JSON)
	.contentType(ContentType.JSON)
	.pathParam("userName", userName)
	.body(payload)
    .when()
    .put(updateurl);
	
	return res;
}
public static Response deleteUser(String userName) {
	String deleteurl=getURL().getString("delete_url");
	Response res=given()
	.pathParam("userName", userName)
    .when()
    .delete(deleteurl);
	
	return res;
}

}
