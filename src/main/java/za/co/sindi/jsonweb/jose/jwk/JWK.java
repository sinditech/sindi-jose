/**
 * 
 */
package za.co.sindi.jsonweb.jose.jwk;

import java.net.URI;
import java.security.cert.X509Certificate;

import za.co.sindi.jsonweb.JWObject;
import za.co.sindi.jsonweb.jose.jwa.Algorithm;

/**
 * @author Bienfait Sindi
 * @since 01 April 2016
 *
 */
public interface JWK extends JWObject {

	public KeyType getKeyType();
	
	public PublicKeyUse getPublicKeyUse();

	public KeyOperation[] getKeyOperations();
	
	public Algorithm getAlgorithm();
	
	public String getKeyId();
	
	public URI getX509URI();
	
	public X509Certificate[] getX509CertificateChains();
	
	public String getX509CertificateSHA1Thumbprint();
	
	public String getX509CertificateSHA256Thumbprint();
}
