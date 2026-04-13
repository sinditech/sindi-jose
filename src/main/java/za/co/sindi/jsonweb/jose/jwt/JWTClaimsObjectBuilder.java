/**
 * 
 */
package za.co.sindi.jsonweb.jose.jwt;

import za.co.sindi.jsonweb.JWObjectBuilder;
import za.co.sindi.jsonweb.NumericInstant;
import za.co.sindi.jsonweb.StringOrURI;

/**
 * @author Bienfait Sindi
 * @since 25 May 2017
 *
 */
public interface JWTClaimsObjectBuilder extends JWObjectBuilder<JWTClaims> {

	public JWTClaimsObjectBuilder setIssuer(final StringOrURI issuer);
	
	public JWTClaimsObjectBuilder setSubject(final StringOrURI subject);
	
	public JWTClaimsObjectBuilder setExpirationTime(final NumericInstant expirationTime);
	
	public JWTClaimsObjectBuilder setNotBefore(final NumericInstant notBefore);
	
	public JWTClaimsObjectBuilder setIssuedAt(final NumericInstant issuedAt);
	
	public JWTClaimsObjectBuilder setJwtID(final String jwtID);
}
