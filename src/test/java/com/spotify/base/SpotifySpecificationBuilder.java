package com.spotify.base;

import org.testng.annotations.BeforeClass;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class SpotifySpecificationBuilder {
	
	String baseURI = "https://api.spotify.com";
	public static String accessToken = "BQAWIMK_zWKlmdDQ0M5h5FUjsKrljTrqS8enWIRMHrMxdR8anKp93iYBKAPRPVEveXci0ey_TDPWp4l5Wdk1xOuLF99uS9W4TsIVPvy0dyxJ0HDheMa2tQtEeBFCOkQM1eXso9cmwMD0QlGW4FF2-3xD0Eebux32kNF61UbTfN6PAD_NAu_AOngcSNi7MCVDDck2ooTde55NC-_kM4NL-dBUuac63u5DfQVNDupsOhi0Sc9VmfG9OsvKc-N-_nj7w7uqToeQo8i5fUCDWDbcGlvAxcv_0VKDvCvWVf3onX72MhiD2OCVRpjsR24j";
	public static String playListID = "719yWXDsduvKOk1Mjz6IjF";
	public static String userID = "31cwetdnd4oeo5wq2c7khzkqt5oe";
	public RequestSpecification requestSpecification;
	public ResponseSpecification responseSpecification;
	
		@BeforeClass
		public void requestSpecification() {
			RequestSpecBuilder requestSpecBuilder = new RequestSpecBuilder();
			requestSpecBuilder
			.addHeader("Authorization","Bearer "+accessToken)
			.setBaseUri(baseURI)
			.setBasePath("/v1")
			.setContentType(ContentType.JSON)
			.setAccept(ContentType.JSON)
			.log(LogDetail.ALL);
			
			requestSpecification = requestSpecBuilder.build();
			
			ResponseSpecBuilder responseSpecBuilder = new ResponseSpecBuilder();
			responseSpecBuilder
			.log(LogDetail.ALL);
			
			responseSpecification = responseSpecBuilder.build();
		}
		

}
