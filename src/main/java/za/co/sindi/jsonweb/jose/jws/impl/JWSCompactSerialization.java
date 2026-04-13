/**
 * 
 */
package za.co.sindi.jsonweb.jose.jws.impl;

import java.security.GeneralSecurityException;
import java.security.Key;

import za.co.sindi.commons.utils.Preconditions;
import za.co.sindi.jsonweb.jose.JOSEConstants;
import za.co.sindi.jsonweb.jose.jws.JWSAlgorithm;
import za.co.sindi.jsonweb.jose.jws.JWSException;
import za.co.sindi.jsonweb.jose.jws.JWSJOSEHeader;
import za.co.sindi.jsonweb.jose.jws.JWSPayload;
import za.co.sindi.jsonweb.jose.jws.JWSSerialization;
import za.co.sindi.jsonweb.jose.jws.JWSUtils;
import za.co.sindi.jsonweb.util.Strings;

/**
 * @author Bienfait Sindi
 * @since 07 June 2017
 *
 */
public class JWSCompactSerialization extends JWSSerialization {

	public String serialize(final JWSJOSEHeader jwsJOSEHeader, final JWSPayload jwsPayload, final Key key) throws JWSException {
		Preconditions.checkArgument(jwsJOSEHeader != null, "No JWS JOSE Header was specified.");
		Preconditions.checkState(jwsJOSEHeader.getAlgorithm() != null, "No JWS Algorithm was found.");
		Preconditions.checkArgument(jwsPayload != null, "No JWS Payload was specified.");
//		Preconditions.checkArgument(!JWSAlgorithm.NONE.equals(jwsJOSEHeader.getAlgorithm()) && key != null, "No cryptographic key was specified.");
	
		if (!JWSAlgorithm.NONE.equals(jwsJOSEHeader.getAlgorithm()) && key == null) {
			throw new JWSException("No cryptographic key was specified.");
		}
		
		try {
			StringBuilder sb = new StringBuilder();
			sb.append(Strings.asASCIIString(JWSUtils.encodeJwsJoseHeader(jwsJOSEHeader)))
			  .append(JOSEConstants.JOSE_COMPACT_CONCATENATION_SEPARATOR)
			  .append(payloadDetached ? "" : Strings.asASCIIString(JWSUtils.encodeJwsPayload(jwsPayload)))
			  .append(JOSEConstants.JOSE_COMPACT_CONCATENATION_SEPARATOR)
			  .append(JWSAlgorithm.NONE.equals(jwsJOSEHeader.getAlgorithm()) ? "" : Strings.asASCIIString(generateJwsSignature(JWSUtils.generateJwsSigningInput(jwsJOSEHeader, jwsPayload), key, jwsJOSEHeader.getAlgorithm())));
			
			return sb.toString();
		} catch (GeneralSecurityException e) {
			// TODO Auto-generated catch block
			throw new JWSException(e);
		}
	}
}
