/**
 * 
 */
package za.co.sindi.jsonweb.jose.jwe;

import java.security.Key;

/**
 * @author Bienfait Sindi
 * @since 07 August 2017
 *
 */
public interface ContentEncryptionKeyProvider {

	public Key generateContentEncryptionKey(final JWEAlgorithm algorithm);
}
