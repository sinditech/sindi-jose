/**
 * 
 */
package za.co.sindi.jsonweb.jose.jwk;

import java.net.URI;

import za.co.sindi.commons.utils.Preconditions;
import za.co.sindi.jsonweb.AbstractJWObjectReader;
import za.co.sindi.jsonweb.jose.JOSEConstants;
import za.co.sindi.jsonweb.jose.jwa.Algorithms;
import za.co.sindi.jsonweb.json.JSONArray;
import za.co.sindi.jsonweb.json.JSONObject;
import za.co.sindi.jsonweb.util.Strings;
import za.co.sindi.jsonweb.util.X509CertificateUtils;

/**
 * @author Bienfait Sindi
 * @since 25 May 2017
 *
 */
public abstract class AbstractJWKObjectReader<T extends JWK, B extends JWKObjectBuilder<T,B>> extends AbstractJWObjectReader<T> implements JWKObjectReader<T> {

	/* (non-Javadoc)
	 * @see za.co.sindi.jsonweb.AbstractJWObjectReader#readObjectFully(za.co.sindi.jsonweb.json.JSONObject)
	 */
	@Override
	protected final T readObjectFully(JSONObject jsonObject) throws Exception {
		// TODO Auto-generated method stub
		Preconditions.checkState(jsonObject.containsKey(JWKConstants.JWK_KEY_TYPE) && !jsonObject.isNull(JWKConstants.JWK_KEY_TYPE), "No JWK parameter '" + JWKConstants.JWK_KEY_TYPE + "' found.");
		
		B builder = createJWKObjectBuilder();
		
		if (jsonObject.containsKey(JWKConstants.JWK_PUBLIC_KEY_USE) && !jsonObject.isNull(JWKConstants.JWK_PUBLIC_KEY_USE)) {
			builder.setPublicKeyUse(PublicKeyUse.of(jsonObject.getString(JWKConstants.JWK_PUBLIC_KEY_USE)));
		}
		
		if (jsonObject.containsKey(JWKConstants.JWK_KEY_OPERATIONS) && !jsonObject.isNull(JWKConstants.JWK_KEY_OPERATIONS)) {
			JSONArray jsonArray = jsonObject.getJSONArray(JWKConstants.JWK_KEY_OPERATIONS);
			if (!jsonArray.isEmpty()) {
				for (int i = 0; i < jsonArray.size(); i++) {
					builder.addKeyOperation(KeyOperation.of(jsonArray.getString(i)));
				}
			}
		}
		
		if (jsonObject.containsKey(JOSEConstants.JOSE_HEADER_ALGORITHM) && !jsonObject.isNull(JOSEConstants.JOSE_HEADER_ALGORITHM)) {
			builder.setAlgorithm(Algorithms.getAlgorithm(jsonObject.getString(JOSEConstants.JOSE_HEADER_ALGORITHM)));
		}
		
		if (jsonObject.containsKey(JOSEConstants.JOSE_HEADER_KEY_ID) && !jsonObject.isNull(JOSEConstants.JOSE_HEADER_KEY_ID)) {
			builder.setKeyId(jsonObject.getString(JOSEConstants.JOSE_HEADER_KEY_ID));
		}
		
		if (jsonObject.containsKey(JOSEConstants.JOSE_HEADER_X509_URL) && !jsonObject.isNull(JOSEConstants.JOSE_HEADER_X509_URL)) {
			builder.setX590URI(URI.create(jsonObject.getString(JOSEConstants.JOSE_HEADER_X509_URL)));
		}
		
		if (jsonObject.containsKey(JOSEConstants.JOSE_HEADER_X509_CERTIFICATE_CHAIN) && !jsonObject.isNull(JOSEConstants.JOSE_HEADER_X509_CERTIFICATE_CHAIN)) {
			JSONArray jsonArray = jsonObject.getJSONArray(JOSEConstants.JOSE_HEADER_X509_CERTIFICATE_CHAIN);
			if (!jsonArray.isEmpty()) {
				for (int i = 0; i < jsonArray.size(); i++) {
					builder.addX509Certificate(X509CertificateUtils.base64Decode(Strings.toASCIIBytes(jsonArray.getString(i))));
				}
			}
		}
		
		if (jsonObject.containsKey(JOSEConstants.JOSE_HEADER_X509_CERTIIFICATE_SHA1_THUMBPRINT) && !jsonObject.isNull(JOSEConstants.JOSE_HEADER_X509_CERTIIFICATE_SHA1_THUMBPRINT)) {
			builder.setX509CertificateSHA1Thumbprint(jsonObject.getString(JOSEConstants.JOSE_HEADER_X509_CERTIIFICATE_SHA1_THUMBPRINT));
		}
		
		if (jsonObject.containsKey(JOSEConstants.JOSE_HEADER_X509_CERTIFICATE_SHA256_THUMBPRINT) && !jsonObject.isNull(JOSEConstants.JOSE_HEADER_X509_CERTIFICATE_SHA256_THUMBPRINT)) {
			builder.setX509CertificateSHA1Thumbprint(jsonObject.getString(JOSEConstants.JOSE_HEADER_X509_CERTIFICATE_SHA256_THUMBPRINT));
		}
		
		build(builder, jsonObject);
		return builder.build();
	}
	
	protected abstract B createJWKObjectBuilder();
	protected abstract void build(B jwkObjectBuilder, JSONObject jsonObject) throws Exception;
}
