/**
 * 
 */
package za.co.sindi.jsonweb.jose.jws;

import static za.co.sindi.jsonweb.util.Strings.asUTF8String;
import static za.co.sindi.jsonweb.util.Strings.toASCIIBytes;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.Key;

import za.co.sindi.commons.utils.Preconditions;
import za.co.sindi.jsonweb.jose.jws.impl.DefaultJWSCryptographicAlgorithmFactory;
import za.co.sindi.jsonweb.jose.jws.impl.DefaultJWSObjectReader;
import za.co.sindi.jsonweb.json.JSONObject;
import za.co.sindi.jsonweb.util.Base64URLUtils;
import za.co.sindi.jsonweb.util.JSONUtils;

/**
 * @author Bienfait Sindi
 * @since 23 June 2017
 */
public abstract class JWSDeserialization {

	protected JWSCryptographicAlgorithmFactory jwsCryptographicAlgorithmFactory = new DefaultJWSCryptographicAlgorithmFactory();
	protected boolean payloadDetached;
	
	/**
	 * @param jwsCryptographicAlgorithmFactory the jwsCryptographicAlgorithmFactory to set
	 */
	public void setJwsCryptographicAlgorithmFactory(JWSCryptographicAlgorithmFactory jwsCryptographicAlgorithmFactory) {
		this.jwsCryptographicAlgorithmFactory = jwsCryptographicAlgorithmFactory;
	}
	
	/**
	 * @return the payloadDetached
	 */
	public boolean isPayloadDetached() {
		return payloadDetached;
	}
	
	protected byte[] base64UrlDecode(final String base64UrlEncodedString) {
		return Base64URLUtils.base64UrlDecode(toASCIIBytes(base64UrlEncodedString));
	}
	
	protected JWSJOSEHeader decodeJwsJoseHeader(final String encodedJwsProtectedHeaderString) throws Exception {
		String jsonObjectString = asUTF8String(base64UrlDecode(encodedJwsProtectedHeaderString));
		return decodeJwsJoseHeader(JSONUtils.read(jsonObjectString));
	}
	
	protected JWSJOSEHeader decodeJwsJoseHeader(final JSONObject jwsHeaderJSONObject) throws Exception {
		JWSObjectReader jwsObjectReader = new DefaultJWSObjectReader();
		return jwsObjectReader.readObject(jwsHeaderJSONObject);
	}
	
	protected boolean verifyJwsSignature(final JWSJOSEHeader jwsJoseHeader, final JWSPayload jwsPayload, final Key key, final byte[] jwsSignature) throws IOException, GeneralSecurityException {
		byte[] jwsSigningInput = JWSUtils.generateJwsSigningInput(jwsJoseHeader, jwsPayload);
		
		JWSVerificationCryptographicAlgorithm jwsCryptographicAlgorithm = (JWSVerificationCryptographicAlgorithm) jwsCryptographicAlgorithmFactory.newCryptographicAlgorithm(jwsJoseHeader.getAlgorithm());
		Preconditions.checkState(jwsCryptographicAlgorithm != null, "Couldn't find JWS Digital Signature algorithm for JWS Algorithm '" + jwsJoseHeader.getAlgorithm().getJwaAlgorithmName() + "'");
		jwsCryptographicAlgorithm.initVerify(key);
		jwsCryptographicAlgorithm.update(jwsSigningInput);
		return jwsCryptographicAlgorithm.verify(jwsSignature);
	}
	
	public abstract byte[] getUnsignedJwsPayload();
}
