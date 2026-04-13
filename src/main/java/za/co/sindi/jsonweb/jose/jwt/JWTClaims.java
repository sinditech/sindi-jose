/**
 * 
 */
package za.co.sindi.jsonweb.jose.jwt;

import za.co.sindi.jsonweb.JWObject;
import za.co.sindi.jsonweb.NumericInstant;
import za.co.sindi.jsonweb.StringOrURI;

/**
 * @author Bienfait Sindi
 * @since 31 March 2016
 *
 */
public interface JWTClaims extends JWObject {

	public StringOrURI getIssuer();
	
	public StringOrURI getSubject();
	
	public NumericInstant getExpirationTime();
	
	public NumericInstant getNotBefore();
	
	public NumericInstant getIssuedAt();
	
	public String getJwtID();
}
