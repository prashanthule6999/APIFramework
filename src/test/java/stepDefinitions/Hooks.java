package stepDefinitions;

import java.io.IOException;

import io.cucumber.java.Before;

public class Hooks {

	@Before("@deletePlaceAPI")
	public void beforeScenario() throws IOException {
		placeValidation obj = new placeValidation();
		if (placeValidation.place_id == null) {
			obj.add_place_payload("Prashant", "Marathi", "Maharashtra");
			obj.user_call_with_http_request("addPlaceAPI", "Post");
			obj.verify_placeid_created_maps_to_using("Prashant", "getPlaceAPI");
		}
	}
}