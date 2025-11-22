package com.spotify.testscenarios;

import static com.spotify.base.SpotifySpecificationBuilder.albumID;
import static com.spotify.base.SpotifySpecificationBuilder.requestSpecification;
import static com.spotify.base.SpotifySpecificationBuilder.responseSpecification;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static com.spotify.route.Routing.*;
import org.testng.annotations.Test;

public class TC02_Album {
	
	
	@Test(priority = 2)
	public void validateGetAlbumByPassingAlbumID() {
		given()
		.spec(requestSpecification())
		.when()
		.get(ALBUM+"/"+albumID)
		.then()
		.spec(responseSpecification())
		.and()
		.statusCode(200)
		.and()
		.body("id", equalTo(albumID));
	}
	
	

}
