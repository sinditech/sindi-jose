/**
 * 
 */
package za.co.sindi.jsonweb.jose.jwe;

import za.co.sindi.jsonweb.jose.jwe.impl.DefaultJWECryptographicAlgorithmFactory;

/**
 * @author Bienfait Sindi
 * @since 23 June 2017
 *
 */
public abstract class JWESerialization {

	protected JWECryptographicAlgorithmFactory jweCryptographicAlgorithmFactory = new DefaultJWECryptographicAlgorithmFactory();
}
