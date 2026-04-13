/**
 * 
 */
package za.co.sindi.jsonweb.util;

import java.util.Base64;
import java.util.Base64.Decoder;
import java.util.Base64.Encoder;

/**
 * @author Bienfait Sindi
 * @since 13 June 2017
 *
 */
public final class Base64URLUtils {

	private static final Encoder BASE64_ENCODER = Base64.getUrlEncoder().withoutPadding();
	private static final Decoder BASE64_DECODER = Base64.getUrlDecoder();
	
	/**
	 * 
	 */
	private Base64URLUtils() {
		super();
		// TODO Auto-generated constructor stub
		throw new AssertionError("Private Constructor.");
	}

	/* (non-Javadoc)
	 * @see za.co.sindi.codec.BinaryEncoder#encode(byte[])
	 */
	public static byte[] base64UrlEncode(byte[] data) {
		// TODO Auto-generated method stub
		return BASE64_ENCODER.encode(data);
	}

	/* (non-Javadoc)
	 * @see za.co.sindi.codec.BinaryDecoder#decode(byte[])
	 */
	public static byte[] base64UrlDecode(byte[] data) {
		// TODO Auto-generated method stub
		return BASE64_DECODER.decode(data);
	}
}
