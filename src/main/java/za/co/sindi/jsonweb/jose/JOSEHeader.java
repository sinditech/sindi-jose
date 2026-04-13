/**
 * 
 */
package za.co.sindi.jsonweb.jose;

import java.net.URI;
import java.security.cert.X509Certificate;
import java.util.Set;

import za.co.sindi.jsonweb.JWObject;
import za.co.sindi.jsonweb.jose.jwa.Algorithm;
import za.co.sindi.jsonweb.jose.jwk.PublicJWK;

/**
 * @author Bienfait Sindi
 * @since 12 May 2016
 *
 */
public interface JOSEHeader<JWA extends Algorithm> extends JWObject {
	
	public JWA getAlgorithm();
	
	public URI getJWKSetURI();
	
	public PublicJWK getJSONWebKey();
	
	public String getKeyId();
	
	public URI getX509URI();
	
	public X509Certificate[] getX509CertificateChains();
	
	public String getX509CertificateSHA1Thumbprint();
	
	public String getX509CertificateSHA256Thumbprint();
	
	public MediaType getType();
	
	public MediaType getContentType();
	
	public String[] getCriticalHeaders();

	public Set<String> getRegisteredHeaderNames();
	public Set<String> getPrivateHeaderNames();
}
