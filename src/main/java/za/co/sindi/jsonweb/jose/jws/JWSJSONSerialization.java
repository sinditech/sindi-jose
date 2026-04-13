/**
 * 
 */
package za.co.sindi.jsonweb.jose.jws;

import java.security.Key;

import za.co.sindi.commons.utils.Preconditions;
import za.co.sindi.jsonweb.jose.jws.impl.DefaultJWSObjectReader;
import za.co.sindi.jsonweb.json.JSONObject;
import za.co.sindi.jsonweb.util.JSONUtils;
import za.co.sindi.jsonweb.util.Strings;

/**
 * @author Bienfait Sindi
 * @since 23 June 2017
 *
 */
public abstract class JWSJSONSerialization extends JWSSerialization {

	protected JWSPayload jwsPayload;

	/**
	 * @param unsignedJwsPayload
	 */
	protected JWSJSONSerialization(JWSPayload jwsPayload) {
		super();
		Preconditions.checkArgument(jwsPayload != null, "No JWS Payload was provided.");
		this.jwsPayload = jwsPayload;
	}
	
	protected String generateJwsSignatureString(final JWSJOSEHeader protectedJwsHeader, final JWSJOSEHeader unprotectedJwsHeader, final Key key) throws JWSException {
		try {
			JWSJOSEHeader jwsJOSEHeader = protectedJwsHeader;
			if (protectedJwsHeader != null && unprotectedJwsHeader != null) {
				JSONObject mergedJSONObject = JSONUtils.merge(protectedJwsHeader.toJSONObject(), unprotectedJwsHeader.toJSONObject());
				JWSObjectReader jwsObjectReader = new DefaultJWSObjectReader();
				jwsJOSEHeader = jwsObjectReader.readObject(mergedJSONObject);
			}
			
			Preconditions.checkState(jwsJOSEHeader.getAlgorithm() != null, "No JWS Algorithm was found.");
			return JWSAlgorithm.NONE.equals(jwsJOSEHeader.getAlgorithm()) ? "" : Strings.asASCIIString(generateJwsSignature(JWSUtils.generateJwsSigningInput(jwsJOSEHeader, jwsPayload), key, jwsJOSEHeader.getAlgorithm()));
		} catch (Exception e) {
			// TODO Auto-generated catch block
			if (e instanceof JWSException) {
				throw (JWSException)e;
			} else {
				throw new JWSException(e);
			}
		}
	}
	
	public abstract JSONObject serialize() throws JWSException;
}
