/**
 * 
 */
package za.co.sindi.jsonweb.util;

import java.io.Reader;
import java.io.StringReader;

import za.co.sindi.commons.utils.Preconditions;
import za.co.sindi.jsonweb.json.JSONBuilderFactory;
import za.co.sindi.jsonweb.json.JSONObject;
import za.co.sindi.jsonweb.json.JSONObjectBuilder;
import za.co.sindi.jsonweb.json.JSONReader;
import za.co.sindi.jsonweb.json.JSONReaderFactory;
import za.co.sindi.jsonweb.json.impl.DefaultJSONBuilderFactory;
import za.co.sindi.jsonweb.json.impl.DefaultJSONReaderFactory;

/**
 * @author Bienfait Sindi
 * @since 05 June 2017
 *
 */
public class JSONUtils {

	private JSONUtils() {
		throw new AssertionError("Private Constructor.");
	}
	
	public static JSONObject merge(final JSONObject jsonObject1, final JSONObject jsonObject2) {
		return merge(jsonObject1, jsonObject2, true);
	}

	public static JSONObject merge(final JSONObject jsonObject1, final JSONObject jsonObject2, boolean failOnDuplicate) {
		Preconditions.checkArgument(jsonObject1 != null, "First JSONObject was not provided.");
		Preconditions.checkArgument(jsonObject2 != null, "Second JSONObject was not provided.");

		JSONBuilderFactory factory = new DefaultJSONBuilderFactory();
		JSONObjectBuilder jsonObjectBuilder = factory.createJSONObjectBuilder();
		for (String key : jsonObject1.keySet()) {
			jsonObjectBuilder.add(key, jsonObject1.get(key));
		}
		
		for (String key : jsonObject2.keySet()) {
			if (failOnDuplicate) {
				Preconditions.checkState(!jsonObject1.containsKey(key), "Duplicate key found '" + key + "'.");
			}
			jsonObjectBuilder.add(key, jsonObject1.get(key));
		}
		
		return jsonObjectBuilder.build();
	}
	
	public static JSONObject read(final String jsonObjectString) {
		return read(jsonObjectString, new DefaultJSONReaderFactory());
	}
	
	public static JSONObject read(final String jsonObjectString, final JSONReaderFactory jsonReaderFactory) {
		return read(new StringReader(jsonObjectString), jsonReaderFactory);
	}
	
	public static JSONObject read(final Reader reader, final JSONReaderFactory jsonReaderFactory) {
//		JSONReaderFactory jsonReaderFactory = new DefaultJSONReaderFactory();
		JSONReader jsonObjectReader = jsonReaderFactory.createReader(reader);
		return jsonObjectReader.readJSONObject();
	}
}
