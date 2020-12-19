package resources;

import java.util.ArrayList;
import java.util.List;

import pojo.AddPlace;
import pojo.Location;

public class TestDataBuild {

	public static AddPlace addPlacePayLoad(String name, String language, String address) {
		AddPlace obj = new AddPlace();
		obj.setAccuracy(50);
		obj.setAddress(address);
		obj.setLanguage(language);
		obj.setPhone_number("(+91) 983 893 3937");
		obj.setWebsite("http://google.com");
		obj.setName(name);

		List<String> type = new ArrayList<String>();
		type.add("shoe park");
		type.add("shop");
		obj.setTypes(type);

		Location location = new Location();
		location.setLat(-38.383494);
		location.setLng(33.427362);
		obj.setLocation(location);
		return obj;
	}

	public static String deletePlacePayLoad(String place_id) {
		return "{\r\n    \"place_id\":\"" + place_id + "\"\r\n}";
	}
}