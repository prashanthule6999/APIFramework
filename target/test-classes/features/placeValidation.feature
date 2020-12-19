Feature: Validating Place API's 

@addPlaceAPI @Regression
Scenario Outline: Verify if place is being successfully added using AddPlaceAPI 
	Given Add Place Payload "<name>" "<language>" "<address>" 
	When  user call "addPlaceAPI" with "Post" http request 
	Then  the API call got success with status code 200 
	And   "status" in response body is "OK" 
	And   "scope" in response body is "APP" 
	And   verify place_Id created maps to "<name>" using "getPlaceAPI" 
	
	Examples: 
		|name   |language |address |
		|Dhoni  |Mallu    |Chennai |
#		|Sachin |Marathi  |Mumbai  |
		
@deletePlaceAPI @Regression 
Scenario: Verify id Delete place functionality is working 
Given Delete Place Payload 
When  user call "deletePlaceAPI" with "Post" http request 
Then  the API call got success with status code 200 
And   "status" in response body is "OK"