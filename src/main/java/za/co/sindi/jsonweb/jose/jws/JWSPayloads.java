/**
 * 
 */
package za.co.sindi.jsonweb.jose.jws;

import za.co.sindi.commons.utils.Preconditions;
import za.co.sindi.jsonweb.json.JSONObject;
import za.co.sindi.jsonweb.util.Strings;

/**
 * @author Bienfait Sindi
 * @since 19 June 2017
 *
 */
public final class JWSPayloads {

	private JWSPayloads() {
		throw new AssertionError("Private Constructor.");
	}
	
	public static JWSPayload newPayload(final String payload) {
		Preconditions.checkArgument(!za.co.sindi.commons.utils.Strings.isNullOrEmpty(payload), "No String payload was provided.");
		
		return new JWSPayload() {
			
			@Override
			public byte[] getEncoded() {
				// TODO Auto-generated method stub
				return Strings.toUTF8Bytes(payload);
			}
		};
	}
	
	public static JWSPayload newPayload(final byte[] payload) {
		Preconditions.checkArgument(payload != null && payload.length > 0, "No payload bytes was provided.");
		
		return new JWSPayload() {
			
			@Override
			public byte[] getEncoded() {
				// TODO Auto-generated method stub
				return payload;
			}
		};
	}
	
	public static JWSPayload newPayload(final JSONObject jsonObject) {
		Preconditions.checkArgument(jsonObject != null, "No JSON Ojbect was provided.");
		
		return newPayload(jsonObject.toString());
	}
}
