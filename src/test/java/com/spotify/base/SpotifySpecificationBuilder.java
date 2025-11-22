package com.spotify.base;

import org.testng.annotations.BeforeClass;

import com.util.PropertyFileUtil;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class SpotifySpecificationBuilder {
	
	public static String propFileNamme = "environment";
	public static String baseURI = PropertyFileUtil.readDataFromPropertyFile(propFileNamme, "uri");
	public static String accessToken = PropertyFileUtil.readDataFromPropertyFile(propFileNamme, "access_token");
	public static String playListID = PropertyFileUtil.readDataFromPropertyFile(propFileNamme, "playlist_id");
	public static String userID = PropertyFileUtil.readDataFromPropertyFile(propFileNamme, "user_id");
	public static String albumID = PropertyFileUtil.readDataFromPropertyFile(propFileNamme, "album_id");
	public RequestSpecification requestSpecification;
	public ResponseSpecification responseSpecification;
	
		public static RequestSpecification requestSpecification() {
			
			return new RequestSpecBuilder()
			.addHeader("Authorization","Bearer "+accessToken)
			.setBaseUri(baseURI)
			.setBasePath("/v1")
			.setContentType(ContentType.JSON)
			.setAccept(ContentType.JSON)
			.log(LogDetail.ALL)
			.build();
		}
		
		public static ResponseSpecification responseSpecification() {
			return new ResponseSpecBuilder()
					.log(LogDetail.ALL).build();
		}

}
