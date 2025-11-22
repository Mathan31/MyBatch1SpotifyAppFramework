package com.spotify.testscenarios;

import static com.spotify.base.SpotifySpecificationBuilder.playListID;
import static com.spotify.base.SpotifySpecificationBuilder.requestSpecification;
import static com.spotify.base.SpotifySpecificationBuilder.responseSpecification;
import static com.spotify.base.SpotifySpecificationBuilder.userID;
import static io.restassured.RestAssured.given;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static com.spotify.route.Routing.*;

import org.testng.annotations.Test;

import com.spotify.pojo.Error;
import com.spotify.pojo.PlayList;

public class TC01_PlayList {
	
	@Test(priority = 1)
	public void validateCreatePlayList() {
		PlayList requestPlayList = new PlayList();
		requestPlayList.setName("Batch 1 New Playlist from RestAssure");
		requestPlayList.setDescription("Batch 1 New Playlist description from RestAssure");
		requestPlayList.set_public(true);
		
		PlayList responsePlayList = given()
		.spec(requestSpecification())
		.body(requestPlayList)
		.when()
		.post(USER+"/"+userID+PLAYLIST)
		.then()
		.spec(responseSpecification())
		.and()
		.statusCode(201)
		.and()
		.extract()
		.response()
		.as(PlayList.class);
		
		assertThat(responsePlayList.getName(), equalTo(requestPlayList.getName()));
		assertThat(responsePlayList.getDescription(), equalTo(requestPlayList.getDescription()));
		assertThat(responsePlayList.get_public(), equalTo(requestPlayList.get_public()));
	}
	
	@Test(priority = 2)
	public void validateGetPlayListByPassingPlayListID() {
		given()
		.spec(requestSpecification())
		.when()
		.get(PLAYLIST+"/"+playListID)
		.then()
		.spec(responseSpecification())
		.and()
		.statusCode(200);
	}
	
	@Test(priority = 3)
	public void validateUpdatPlayList() {
		
		PlayList requestPlayList = new PlayList();
		requestPlayList.setName("Update Batch 1 New Playlist from RestAssure");
		requestPlayList.setDescription("Update Batch 1 New Playlist description from RestAssure");
		requestPlayList.set_public(true);
		
		given()
		.spec(requestSpecification())
		.body(requestPlayList)
		.when()
		.put(PLAYLIST+"/"+playListID)
		.then()
		.spec(responseSpecification())
		.and()
		.statusCode(200);
				
	}
	
	@Test(priority = 4)
	public void validateCreatePlayListWithoutmandatoryFieldError() {
		PlayList requestPlayList = new PlayList();
		requestPlayList.setName("");
		requestPlayList.setDescription("Batch 1 New Playlist description from RestAssure");
		requestPlayList.set_public(true);
		
		Error responseError = given()
		.spec(requestSpecification())
		.body(requestPlayList)
		.when()
		.post(USER+"/"+userID+"/playlists")
		.then()
		.spec(responseSpecification())
		.and()
		.statusCode(400)
		.and()
		.extract()
		.response()
		.as(Error.class);
		
		assertThat(responseError.getError().getStatus(), equalTo(400));
		assertThat(responseError.getError().getMessage(),equalTo("Missing required field: name"));
		
	}

}
