/**
 * 
 */
package za.co.sindi.jsonweb.jose.jwk.impl;

import java.util.ArrayList;
import java.util.Collection;

import za.co.sindi.jsonweb.AbstractJWObject;
import za.co.sindi.jsonweb.jose.jwk.JWKConstants;
import za.co.sindi.jsonweb.jose.jwk.JWK;
import za.co.sindi.jsonweb.jose.jwk.JWKSet;
import za.co.sindi.jsonweb.json.JSONArrayBuilder;
import za.co.sindi.jsonweb.json.JSONObject;
import za.co.sindi.jsonweb.json.JSONObjectBuilder;
import za.co.sindi.jsonweb.json.impl.DefaultJSONArrayBuilder;
import za.co.sindi.jsonweb.json.impl.DefaultJSONObjectBuilder;

/**
 * @author buhake.sindi
 * @since 05 May 2016
 *
 */
public class JWKKeySet extends AbstractJWObject implements JWKSet {
	
	private Collection<JWK> keys;

	/* (non-Javadoc)
	 * @see za.co.sindi.jsonweb.jose.jwk.JWKSet#getAllKeys()
	 */
	@Override
	public JWK[] getAllKeys() {
		// TODO Auto-generated method stub
		if (keys == null) {
			return null;
		}
		
		return keys.toArray(new JWK[keys.size()]);
	}

	/* (non-Javadoc)
	 * @see za.co.sindi.jsonweb.jose.jwk.JWKSet#addKey(za.co.sindi.jsonweb.jose.jwk.JWK)
	 */
	public void addKey(JWK key) {
		// TODO Auto-generated method stub
		if (key != null) {
			if (keys == null) {
				keys = new ArrayList<JWK>();
			}
			
			keys.add(key);
		}
	}

	/* (non-Javadoc)
	 * @see za.co.sindi.jsonweb.JWObject#toJSONObject()
	 */
	@Override
	public JSONObject toJSONObject() throws Exception {
		// TODO Auto-generated method stub
		JSONObjectBuilder jsonObjectBuilder = new DefaultJSONObjectBuilder();
		JSONArrayBuilder jsonArrayBuilder = new DefaultJSONArrayBuilder();
		JWK[] keys = getAllKeys();
		if (keys != null) {
			for (JWK key : keys) {
				jsonArrayBuilder.add(key.toJSONObject());
			}
			jsonObjectBuilder.add(JWKConstants.JWK_KEYS, jsonArrayBuilder);
		}
		return jsonObjectBuilder.build();
	}
}
