/**
 * 
 */
package za.co.sindi.jsonweb.util;

import java.io.ByteArrayInputStream;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.Base64;
import java.util.Base64.Decoder;
import java.util.Base64.Encoder;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * @author Bienfait Sindi
 * @since 10 April 2016
 *
 */
public final class X509CertificateUtils {

	private static final Logger LOGGER = Logger.getLogger(X509CertificateUtils.class.getName());
	private static final CertificateFactory X509_CERTIFICATE_FACTORY;
	private static final Encoder BASE64_ENCODER = Base64.getEncoder();
	private static final Decoder BASE64_DECODER = Base64.getDecoder();
	
	static {
		try {
			X509_CERTIFICATE_FACTORY = CertificateFactory.getInstance("X.509");
		} catch (CertificateException e) {
			// TODO Auto-generated catch block
			LOGGER.log(Level.SEVERE, "Error instantiating class statically.", e);
			throw new InstantiationError("Cannot instantiate util class.");
		}
	}
	
	private X509CertificateUtils() {
		throw new AssertionError("Private Constructor.");
	}
	
	public static String base64Encode(X509Certificate certificate) throws CertificateEncodingException {
		return new String(BASE64_ENCODER.encode(certificate.getEncoded()));
	}
	
	public static X509Certificate base64Decode(final byte[] encodedBytes) throws CertificateException {
//		CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
		return (X509Certificate) X509_CERTIFICATE_FACTORY.generateCertificate(new ByteArrayInputStream(BASE64_DECODER.decode(encodedBytes)));
	}
	
	public static byte[] getSHA1Thumbprint(X509Certificate certificate) throws CertificateEncodingException, NoSuchAlgorithmException {
		return DigestUtils.sha1Digest(certificate.getEncoded());
	}
	
	public static byte[] getSHA256Thumbprint(X509Certificate certificate) throws CertificateEncodingException, NoSuchAlgorithmException {
		return DigestUtils.sha256Digest(certificate.getEncoded());
	}
	
	public static String getBase64URLSHA1Thumbprint(X509Certificate certificate) throws CertificateEncodingException, NoSuchAlgorithmException {
		return new String(Base64URLUtils.base64UrlEncode(getSHA1Thumbprint(certificate)));
	}
	
	public static String getBase64URLSHA256Thumbprint(X509Certificate certificate) throws CertificateEncodingException, NoSuchAlgorithmException {
		return new String(Base64URLUtils.base64UrlEncode(getSHA256Thumbprint(certificate)));
	}
}
