/**
 * 
 */
package za.co.sindi.jsonweb.jose.jwt.impl;

import za.co.sindi.commons.utils.Preconditions;
import za.co.sindi.jsonweb.NumericInstant;
import za.co.sindi.jsonweb.StringOrURI;
import za.co.sindi.jsonweb.jose.JOSE;
import za.co.sindi.jsonweb.jose.jwt.JWTClaims;
import za.co.sindi.jsonweb.jose.jwt.JWTClaimsObjectBuilder;
import za.co.sindi.jsonweb.jose.jwt.JWTClaimsObjectReader;
import za.co.sindi.jsonweb.jose.jwt.JWTConstants;
import za.co.sindi.jsonweb.json.JSONObject;

/**
 * @author Bienfait Sindi
 * @since 25 May 2017
 *
 */
public class DefaultJWTClaimsObjectReader implements JWTClaimsObjectReader {

	/* (non-Javadoc)
	 * @see za.co.sindi.jsonweb.JWObjectReader#readObject(za.co.sindi.jsonweb.json.JSONObject)
	 */
	@Override
	public JWTClaims readObject(JSONObject jsonObject) throws Exception {
		// TODO Auto-generated method stub
		Preconditions.checkArgument(jsonObject != null, "No JSON object was provided.");
		
		JWTClaimsObjectBuilder builder = JOSE.createJWTClaimsObjectBuilder();
		if (jsonObject.containsKey(JWTConstants.JWT_CLAIM_ISSUER) && !jsonObject.isNull(JWTConstants.JWT_CLAIM_ISSUER)) {
			builder.setIssuer(new StringOrURI(jsonObject.getString(JWTConstants.JWT_CLAIM_ISSUER)));
		}
		
		if (jsonObject.containsKey(JWTConstants.JWT_CLAIM_SUBJECT) && !jsonObject.isNull(JWTConstants.JWT_CLAIM_SUBJECT)) {
			builder.setSubject(new StringOrURI(jsonObject.getString(JWTConstants.JWT_CLAIM_SUBJECT)));
		}
		
		if (jsonObject.containsKey(JWTConstants.JWT_CLAIM_EXPIRATION_TIME) && !jsonObject.isNull(JWTConstants.JWT_CLAIM_EXPIRATION_TIME)) {
			builder.setExpirationTime(new NumericInstant(jsonObject.getLong(JWTConstants.JWT_CLAIM_EXPIRATION_TIME)));
		}
		
		if (jsonObject.containsKey(JWTConstants.JWT_CLAIM_NOT_BEFORE) && !jsonObject.isNull(JWTConstants.JWT_CLAIM_NOT_BEFORE)) {
			builder.setNotBefore(new NumericInstant(jsonObject.getLong(JWTConstants.JWT_CLAIM_NOT_BEFORE)));
		}
		
		if (jsonObject.containsKey(JWTConstants.JWT_CLAIM_ISSUED_AT) && !jsonObject.isNull(JWTConstants.JWT_CLAIM_ISSUED_AT)) {
			builder.setNotBefore(new NumericInstant(jsonObject.getLong(JWTConstants.JWT_CLAIM_ISSUED_AT)));
		}
		
		if (jsonObject.containsKey(JWTConstants.JWT_CLAIM_JWT_ID) && !jsonObject.isNull(JWTConstants.JWT_CLAIM_JWT_ID)) {
			builder.setJwtID(jsonObject.getString(JWTConstants.JWT_CLAIM_JWT_ID));
		}
		
		return builder.build();
	}
}
