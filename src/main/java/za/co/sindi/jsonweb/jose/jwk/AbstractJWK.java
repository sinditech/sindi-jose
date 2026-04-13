/**
 * 
 */
package za.co.sindi.jsonweb.jose.jwk;

import java.net.URI;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import za.co.sindi.commons.utils.Preconditions;
import za.co.sindi.jsonweb.AbstractJWObject;
import za.co.sindi.jsonweb.jose.JOSEConstants;
import za.co.sindi.jsonweb.jose.jwa.Algorithm;
import za.co.sindi.jsonweb.json.JSONArrayBuilder;
import za.co.sindi.jsonweb.json.JSONBuilderFactory;
import za.co.sindi.jsonweb.json.JSONObject;
import za.co.sindi.jsonweb.json.JSONObjectBuilder;
import za.co.sindi.jsonweb.json.impl.DefaultJSONBuilderFactory;
import za.co.sindi.jsonweb.util.URLUtils;
import za.co.sindi.jsonweb.util.X509CertificateUtils;

/**
 * @author Bienfait Sindi
 * @since 08 April 2016
 *
 */
public abstract class AbstractJWK extends AbstractJWObject implements JWK {

	private KeyType keyType;
	private PublicKeyUse publicKeyUse;
	private List<KeyOperation> keyOperations;
	private Algorithm algorithm;
	private String keyId;
	private URI x509URI;
	private List<X509Certificate> x509CertificateChains;
	private String x509CertificateSHA1Thumbprint;
	private String x509CertificateSHA256Thumbprint;
	
	/**
	 * @param keyType
	 */
	protected AbstractJWK(KeyType keyType) {
		super();
		Preconditions.checkArgument(keyType != null, "No " + JWKConstants.JWK_KEY_TYPE + " was specified.");
		this.keyType = keyType;
	}

	/* (non-Javadoc)
	 * @see za.co.sindi.jsonweb.JWObject#toJSONObject()
	 */
	public JSONObject toJSONObject() throws Exception {
		// TODO Auto-generated method stub
		JSONBuilderFactory factory = new DefaultJSONBuilderFactory();
		JSONObjectBuilder jsonObjectBuilder = factory.createJSONObjectBuilder();
		
		jsonObjectBuilder.add(JWKConstants.JWK_KEY_TYPE, getKeyType().toString());
		
		PublicKeyUse keyUse = getPublicKeyUse();
		if (keyUse != null) {
			jsonObjectBuilder.add(JWKConstants.JWK_PUBLIC_KEY_USE, keyUse.toString());
		}
		
		KeyOperation[] operations = getKeyOperations();
		if (operations != null) {
			JSONArrayBuilder jsonArrayBuilder = factory.createJSONArrayBuilder();
			for (KeyOperation operation : operations) {
				jsonArrayBuilder.add(operation.toString());
			}
			
			jsonObjectBuilder.add(JWKConstants.JWK_KEY_OPERATIONS, jsonArrayBuilder);
		}
		
		Algorithm algorithm = getAlgorithm();
		if (algorithm != null) {
			jsonObjectBuilder.add(JOSEConstants.JOSE_HEADER_ALGORITHM, algorithm.getJwaAlgorithmName());
		}
		
		String keyId = getKeyId();
		if (keyId != null) {
			jsonObjectBuilder.add(JOSEConstants.JOSE_HEADER_KEY_ID, keyId);
		}
		
		URI x509URI = getX509URI();
		if (x509URI != null) {
			jsonObjectBuilder.add(JOSEConstants.JOSE_HEADER_X509_URL, x509URI.toString());
		}
		
		X509Certificate[] x509CertificateChains = getX509CertificateChains();
		if (x509CertificateChains != null) {
			JSONArrayBuilder jsonArrayBuilder = factory.createJSONArrayBuilder();
			for (X509Certificate x509CertificateChain : x509CertificateChains) {
				jsonArrayBuilder.add(X509CertificateUtils.base64Encode(x509CertificateChain));
			}
			
			jsonObjectBuilder.add(JOSEConstants.JOSE_HEADER_X509_CERTIFICATE_CHAIN, jsonArrayBuilder);
		}
		
		String x509SHA1Thumbprint = getX509CertificateSHA1Thumbprint();
		if (x509SHA1Thumbprint != null) {
			jsonObjectBuilder.add(JOSEConstants.JOSE_HEADER_X509_CERTIIFICATE_SHA1_THUMBPRINT, x509SHA1Thumbprint);
		}
		
		String x509SHA256Thumbprint = getX509CertificateSHA256Thumbprint();
		if (x509SHA256Thumbprint != null) {
			jsonObjectBuilder.add(JOSEConstants.JOSE_HEADER_X509_CERTIFICATE_SHA256_THUMBPRINT, x509SHA256Thumbprint);
		}
		
		populateJSONObject(jsonObjectBuilder);
		return jsonObjectBuilder.build();
	}
	

	/* (non-Javadoc)
	 * @see za.co.sindi.jsonweb.jose.jwk.JWK#getKeyType()
	 */
	public KeyType getKeyType() {
		// TODO Auto-generated method stub
		return keyType;
	}

	/* (non-Javadoc)
	 * @see za.co.sindi.jsonweb.jose.jwk.JWK#getPublicKeyUse()
	 */
	public PublicKeyUse getPublicKeyUse() {
		// TODO Auto-generated method stub
		return publicKeyUse;
	}

	/* (non-Javadoc)
	 * @see za.co.sindi.jsonweb.jose.jwk.JWK#setPublicKeyUse(za.co.sindi.jsonweb.jose.jwk.PublicKeyUse)
	 */
	public void setPublicKeyUse(PublicKeyUse publicKeyUse) {
		// TODO Auto-generated method stub
		this.publicKeyUse = publicKeyUse;
	}

	/* (non-Javadoc)
	 * @see za.co.sindi.jsonweb.jose.jwk.JWK#addKeyOperation(za.co.sindi.jsonweb.jose.jwk.KeyOperation)
	 */
	public void addKeyOperation(KeyOperation keyOperation) {
		// TODO Auto-generated method stub
		if (keyOperation != null) {
			if (keyOperations == null) {
				keyOperations = new ArrayList<KeyOperation>();
			}
			
			keyOperations.add(keyOperation);
		}
	}

	/* (non-Javadoc)
	 * @see za.co.sindi.jsonweb.jose.jwk.JWK#getKeyOperations()
	 */
	public KeyOperation[] getKeyOperations() {
		// TODO Auto-generated method stub
		if (keyOperations == null) {
			return null;
		}
		
		return keyOperations.toArray(new KeyOperation[keyOperations.size()]);
	}

	/* (non-Javadoc)
	 * @see za.co.sindi.jsonweb.jose.jwk.JWK#setKeyOperations(za.co.sindi.jsonweb.jose.jwk.KeyOperation[])
	 */
	public void setKeyOperations(KeyOperation[] keyOperations) {
		// TODO Auto-generated method stub
		if (keyOperations != null) {
			if (this.keyOperations == null) {
				this.keyOperations = new ArrayList<KeyOperation>();
			}
			
			this.keyOperations.addAll(Arrays.asList(keyOperations));
		}
	}

	/* (non-Javadoc)
	 * @see za.co.sindi.jsonweb.jose.jwk.JWK#getAlgorithm()
	 */
	public Algorithm getAlgorithm() {
		// TODO Auto-generated method stub
		return algorithm;
	}

	/* (non-Javadoc)
	 * @see za.co.sindi.jsonweb.jose.jwk.JWK#setAlgorithm(za.co.sindi.jsonweb.jose.jwa.Algorithm)
	 */
	public void setAlgorithm(Algorithm algorithm) {
		// TODO Auto-generated method stub
		this.algorithm = algorithm;
	}

	/* (non-Javadoc)
	 * @see za.co.sindi.jsonweb.jose.jwk.JWK#getKeyId()
	 */
	public String getKeyId() {
		// TODO Auto-generated method stub
		return keyId;
	}

	/* (non-Javadoc)
	 * @see za.co.sindi.jsonweb.jose.jwk.JWK#setKeyId(java.lang.String)
	 */
	public void setKeyId(String keyId) {
		// TODO Auto-generated method stub
		this.keyId = keyId;
	}

	/* (non-Javadoc)
	 * @see za.co.sindi.jsonweb.jose.jwk.JWK#getX509URI()
	 */
	public URI getX509URI() {
		// TODO Auto-generated method stub
		return x509URI;
	}

	/* (non-Javadoc)
	 * @see za.co.sindi.jsonweb.jose.jwk.JWK#setX590URI(java.net.URI)
	 */
	public void setX590URI(URI x509URI) {
		// TODO Auto-generated method stub
		if (x509URI != null) {
			Preconditions.checkSate(URLUtils.exists(x509URI), "X.509 URI " + x509URI.toString() + " does not exist.");
			Preconditions.checkState("https".equalsIgnoreCase(x509URI.getScheme()), "X.509 URI " + x509URI.toString() + " is not a secured HTTP protocol https.");
		}
//		setParameter(JOSEConstants.JWK_X509_URL, uri);
		this.x509URI = x509URI;
	}

	/* (non-Javadoc)
	 * @see za.co.sindi.jsonweb.jose.jwk.JWK#addX509Certificate(java.security.cert.X509Certificate)
	 */
	public void addX509Certificate(X509Certificate x509Certificate) {
		// TODO Auto-generated method stub
		if (x509Certificate != null) {
			if (x509CertificateChains == null) {
				x509CertificateChains = new ArrayList<X509Certificate>();
			}
			
			x509CertificateChains.add(x509Certificate);
		}
	}

	/* (non-Javadoc)
	 * @see za.co.sindi.jsonweb.jose.jwk.JWK#getX509CertificateChains()
	 */
	public X509Certificate[] getX509CertificateChains() {
		// TODO Auto-generated method stub
		if (x509CertificateChains != null) {
			return x509CertificateChains.toArray(new X509Certificate[x509CertificateChains.size()]);
		}
		
		return null;
	}

	/* (non-Javadoc)
	 * @see za.co.sindi.jsonweb.jose.jwk.JWK#setX509CertificateChains(java.security.cert.X509Certificate[])
	 */
	public void setX509CertificateChains(X509Certificate[] x509CertificateChains) {
		// TODO Auto-generated method stub
		if (x509CertificateChains != null) {
			if (this.x509CertificateChains == null) {
				this.x509CertificateChains = new ArrayList<X509Certificate>();
			}
			this.x509CertificateChains.addAll(Arrays.asList(x509CertificateChains));
		} 
	}

	/* (non-Javadoc)
	 * @see za.co.sindi.jsonweb.jose.jwk.JWK#getX509CertificateSHA1Thumbprint()
	 */
	public String getX509CertificateSHA1Thumbprint() {
		// TODO Auto-generated method stub
		return x509CertificateSHA1Thumbprint;
	}

	/* (non-Javadoc)
	 * @see za.co.sindi.jsonweb.jose.jwk.JWK#setX509CertificateSHA1Thumbprint(java.lang.String)
	 */
	public void setX509CertificateSHA1Thumbprint(String x509CertificateSHA1Thumbprint) {
		// TODO Auto-generated method stub
		this.x509CertificateSHA1Thumbprint = x509CertificateSHA1Thumbprint;
	}

	/* (non-Javadoc)
	 * @see za.co.sindi.jsonweb.jose.jwk.JWK#getX509CertificateSHA256Thumbprint()
	 */
	public String getX509CertificateSHA256Thumbprint() {
		// TODO Auto-generated method stub
		return x509CertificateSHA256Thumbprint;
	}

	/* (non-Javadoc)
	 * @see za.co.sindi.jsonweb.jose.jwk.JWK#setX509CertificateSHA256Thumbprint(java.lang.String)
	 */
	public void setX509CertificateSHA256Thumbprint(String x509CertificateSHA256Thumbprint) {
		// TODO Auto-generated method stub
		this.x509CertificateSHA256Thumbprint = x509CertificateSHA256Thumbprint;
	}
	
	protected abstract void populateJSONObject(final JSONObjectBuilder jsonObjectBuilder);
}
