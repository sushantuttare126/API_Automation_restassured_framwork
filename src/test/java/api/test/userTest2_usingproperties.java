package api.test;

import static org.hamcrest.Matchers.equalTo;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.ITestContext;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.UserEndPoints;
import api.endpoints.UserEndPoints2_usingProperties;
import api.payloads.userPOJO;
import io.restassured.response.Response;

public class userTest2_usingproperties {
	
	Faker faker;
	userPOJO payload;
	
	public Logger logger;
	
	@BeforeClass
	public void setup() {
		
		 faker = new Faker();
		payload=new userPOJO();
		payload.setId(faker.idNumber().hashCode());
		payload.setUsername(faker.name().username());
		payload.setFirstName(faker.name().firstName());
		payload.setLastName(faker.name().lastName());
		payload.setEmail(faker.internet().safeEmailAddress());
		payload.setPassword(faker.internet().password(5, 10));
		payload.setPhone(faker.phoneNumber().cellPhone());
		
		
		logger=LogManager.getLogger(this.getClass());
		
	}
	
	@Test(priority=1)
	public void testPostUser() {
		
		logger.info("starting testcase  testpostuser");
		Response res=UserEndPoints2_usingProperties.createUser(payload);
		res.then().log().all();
		Assert.assertEquals(res.getStatusCode(), 200);
		logger.info("exited testcase  testpostuser");
		res.then().body("code",equalTo(200));
				
	}
	
	@Test(priority=2)
public void testGetUser() {
		logger.info("starting testcase  testgetuser");
		Response res=UserEndPoints2_usingProperties.GetUser(this.payload.getUsername());
		res.then().log().all();
		res.then().statusCode(200);
		logger.info("exited testcase  testgetuser");
		Assert.assertEquals(res.getStatusCode(), 200);
		
		
		
	}
	
	@Test(priority=3)
	public void testUpdateUser() {
		logger.info("starting testcase  testupdateuser");
		//update data using same payload
		payload.setFirstName(faker.name().firstName());
		payload.setLastName(faker.name().lastName());
		payload.setEmail(faker.internet().safeEmailAddress());
		
		
		Response res=UserEndPoints2_usingProperties.updateUser(payload,this.payload.getUsername());
		res.then().log().body();
		Assert.assertEquals(res.getStatusCode(), 200);		
		//res.then().body("username",equalTo(this.payload.getUsername()));
		
		
		//check data after update
		Response res1=UserEndPoints2_usingProperties.GetUser(this.payload.getUsername());
		res1.then().log().all();
		res1.then().statusCode(200);
		logger.info("ending testcase  testupdateuser");
	}
	
	@Test(priority=4)
	public void testDeleteUser() {
			
			Response res=UserEndPoints2_usingProperties.deleteUser(this.payload.getUsername());
			res.then().log().all();
			res.then().statusCode(200);
			Assert.assertEquals(res.getStatusCode(), 200);
			
			
			
		}

}
