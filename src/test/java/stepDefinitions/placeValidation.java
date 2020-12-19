package stepDefinitions;

import static io.restassured.RestAssured.given;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import static org.junit.Assert.*;
import java.io.IOException;
import resources.APIResources;
import resources.TestDataBuild;
import resources.TestUtils;

public class placeValidation extends TestUtils {

	RequestSpecification res;
	ResponseSpecification resSpec;
	Response response;
	static String place_id;

	@Given("Add Place Payload {string} {string} {string}")
	public void add_place_payload(String name, String language, String address) throws IOException {
		res = given().spec(requestSpecification()).body(TestDataBuild.addPlacePayLoad(name, language, address));
	}

	@When("user call {string} with {string} http request")
	public void user_call_with_http_request(String resource, String method) {

		APIResources resources = APIResources.valueOf(resource);

		resSpec = new ResponseSpecBuilder().expectStatusCode(200).build();

		if (method.equalsIgnoreCase("post")) {
			response = res.when().post(resources.getResource());
		} else if (method.equalsIgnoreCase("get")) {
			response = res.when().get(resources.getResource());
		}
	}

	@Then("the API call got success with status code {int}")
	public void the_api_call_got_success_with_status_code(Integer statusCode) {
		assertEquals(200, response.getStatusCode());
	}

	@And("{string} in response body is {string}")
	public void in_response_body_is(String keyValue, String expectedValue) {
		String kv = TestUtils.getJsonPath(response, keyValue);
		assertEquals(kv, expectedValue);
	}

	@And("verify place_Id created maps to {string} using {string}")
	public void verify_placeid_created_maps_to_using(String str1, String resource) throws IOException {
		place_id = TestUtils.getJsonPath(response, "place_id");

		res = given().spec(requestSpecification()).queryParam("place_id", place_id);
		user_call_with_http_request(resource, "GET");

		String actual_name = TestUtils.getJsonPath(response, "name");
		assertEquals("Dhoni", actual_name);

	}

	@Given("Delete Place Payload")
	public void delete_place_Payload() throws IOException {
		res = given().spec(requestSpecification()).body(TestDataBuild.deletePlacePayLoad(place_id));
	}
}