/**
 * 
 */
package za.co.sindi.jsonweb.jose.jwk;

/**
 * @author Bienfait Sindi
 * @since 07 July 2017
 *
 */
public final class JWKUtils {

	private JWKUtils() {
		throw new AssertionError("Private Constructor.");
	}
	
	public static JWK getJwkKey(final JWKSet jwkSet, final String keyId) {
		if (jwkSet != null && jwkSet.getAllKeys() != null) {
			for (JWK jwk : jwkSet.getAllKeys()) {
				if (jwk.getKeyId().equals(keyId)) {
					return jwk;
				}
			}
		}
		
		return null;
	}
}
