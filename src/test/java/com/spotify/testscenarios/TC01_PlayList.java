package com.spotify.testscenarios;

import org.testng.annotations.Test;

import com.spotify.base.SpotifySpecificationBuilder;
import static io.restassured.RestAssured.given;

public class TC01_PlayList extends SpotifySpecificationBuilder{
	
	@Test(priority = 1)
	public void validateCreatePlayList() {
		String payLoad = "{\r\n"
				+ "    \"name\": \"Batch 1 New Playlist from RestAssure\",\r\n"
				+ "    \"description\": \"Batch 1 New Playlist description from RestAssure \",\r\n"
				+ "    \"public\": true\r\n"
				+ "}";
		given()
		.spec(requestSpecification)
		.body(payLoad)
		.when()
		.post("/users/"+userID+"/playlists")
		.then()
		.spec(responseSpecification)
		.and()
		.statusCode(201);
		
	}
	
	@Test(priority = 2)
	public void validateGetPlayListByPassingPlayListID() {
		given()
		.spec(requestSpecification)
		.when()
		.get("/playlists/"+playListID)
		.then()
		.spec(responseSpecification)
		.and()
		.statusCode(200);
	}
	
	@Test(priority = 3)
	public void validateUpdatPlayList() {
		String payLoad = "{\r\n"
				+ "    \"name\": \"Update Batch 1 New Playlist from RestAssure\",\r\n"
				+ "    \"description\": \"Update Batch 1 New Playlist description from RestAssure \",\r\n"
				+ "    \"public\": true\r\n"
				+ "}";
		given()
		.spec(requestSpecification)
		.body(payLoad)
		.when()
		.put("/playlists/"+playListID)
		.then()
		.spec(responseSpecification)
		.and()
		.statusCode(200);
		
	}
	
	@Test(priority = 4)
	public void validateCreatePlayListWithoutmandatoryFieldError() {
		String payLoad = "{\r\n"
				+ "    \"name\": \"\",\r\n"
				+ "    \"description\": \"Batch 1 New Playlist description from Postman \",\r\n"
				+ "    \"public\": true\r\n"
				+ "}";
		given()
		.spec(requestSpecification)
		.body(payLoad)
		.when()
		.post("/users/"+userID+"/playlists")
		.then()
		.spec(responseSpecification)
		.and()
		.statusCode(400);
		
	}
	
	
	
	
	
	
	

}
