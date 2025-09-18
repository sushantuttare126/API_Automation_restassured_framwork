package api.test;

import static org.hamcrest.Matchers.equalTo;

import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;

import api.endpoints.UserEndPoints;
import api.payloads.userPOJO;
import api.utilities.Dataprovider;
import io.restassured.response.Response;

public class UsertestWithDataprovider {
	
	userPOJO payload; 
	@Test(priority=1,dataProvider="getUserData",dataProviderClass =Dataprovider.class )
	public void testPostUser(Map<?,?> map) {
		payload=new userPOJO();
		payload.setId(Integer.parseInt(map.get("UserID").toString()));
		payload.setUsername(map.get("UserName").toString());
		payload.setFirstName(map.get("FirstName").toString());
		payload.setLastName(map.get("LastName").toString());
		payload.setEmail(map.get("Email").toString());
		payload.setPassword(map.get("Password").toString());
		payload.setPassword(map.get("Phone").toString());
		
		
		Response res=UserEndPoints.createUser(payload);
		res.then().log().all();
		Assert.assertEquals(res.getStatusCode(), 200);
		res.then().body("code",equalTo(200));
				
	}

}
