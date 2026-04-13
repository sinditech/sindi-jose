/**
 * 
 */
package za.co.sindi.jsonweb.jose.jwe;

/**
 * @author Bienfait Sindi
 * @since 01 April 2016
 *
 */
public final class JWEConstants {

	private JWEConstants() {
		throw new AssertionError("Private Constructor.");
	}
	
	//JWE Headers
	public static final String JWE_HEADER_ENCRYPTION_ALGORITHM = "enc";
	public static final String JWE_HEADER_COMPRESSION_ALGORITHM = "zip";
	
	public static final String JWE_JCA_A128CBC_HS256 = "AES/CBC/PKCS5Padding";
	public static final String JWE_JCA_A192CBC_HS384 = "AES/CBC/PKCS5Padding";
	public static final String JWE_JCA_A256CBC_HS512 = "AES/CBC/PKCS5Padding";
	public static final String JWE_JCA_A128GCM = "AES/GCM/NoPadding";
	public static final String JWE_JCA_A192GCM = "AES/GCM/NoPadding";
	public static final String JWE_JCA_A256GCM = "AES/GCM/NoPadding";
}
