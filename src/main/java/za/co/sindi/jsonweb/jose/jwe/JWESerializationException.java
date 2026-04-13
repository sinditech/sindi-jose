/**
 * 
 */
package za.co.sindi.jsonweb.jose.jwe;

import za.co.sindi.jsonweb.jose.JOSEException;

/**
 * @author Bienfait Sindi
 * @since 13 April 2017
 *
 */
public class JWESerializationException extends JOSEException {

	/**
	 * 
	 */
	private static final long serialVersionUID = 4548499473246328253L;

	/**
	 * 
	 */
	public JWESerializationException() {
		// TODO Auto-generated constructor stub
	}

	/**
	 * @param s
	 */
	public JWESerializationException(String s) {
		super(s);
		// TODO Auto-generated constructor stub
	}

	/**
	 * @param cause
	 */
	public JWESerializationException(Throwable cause) {
		super(cause);
		// TODO Auto-generated constructor stub
	}

	/**
	 * @param message
	 * @param cause
	 */
	public JWESerializationException(String message, Throwable cause) {
		super(message, cause);
		// TODO Auto-generated constructor stub
	}
}
