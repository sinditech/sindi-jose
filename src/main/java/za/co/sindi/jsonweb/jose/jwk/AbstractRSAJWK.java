/**
 * 
 */
package za.co.sindi.jsonweb.jose.jwk;

import za.co.sindi.jsonweb.Base64URLUInt;
import za.co.sindi.jsonweb.json.JSONObjectBuilder;

/**
 * @author Bienfait Sindi
 * @since 19 April 2016
 *
 */
public abstract class AbstractRSAJWK extends AbstractJWK implements RSAJWK {

	private Base64URLUInt modulus;
	private Base64URLUInt publicExponent;
	
	/**
	 * 
	 */
	protected AbstractRSAJWK() {
		super(KeyType.RSA);
		// TODO Auto-generated constructor stub
	}

	/* (non-Javadoc)
	 * @see za.co.sindi.jsonweb.jose.jwk.AbstractJWK#populateJSONObject(za.co.sindi.jsonweb.json.JSONObjectBuilder)
	 */
	@Override
	protected void populateJSONObject(JSONObjectBuilder jsonObjectBuilder) {
		// TODO Auto-generated method stub
		jsonObjectBuilder.add(JWKConstants.RSA_PARAM_MODULUS, getModulus().getJSONValue());
		jsonObjectBuilder.add(JWKConstants.RSA_PARAM_EXPONENT_PUBLIC, getPublicExponent().getJSONValue());
	}

	/* (non-Javadoc)
	 * @see za.co.sindi.jsonweb.jose.jwk.RSAJWK#getModulus()
	 */
	public Base64URLUInt getModulus() {
		// TODO Auto-generated method stub
		return modulus;
	}
	
	public void setModulus(Base64URLUInt modulus) {
		// TODO Auto-generated method stub
		this.modulus = modulus;
	}

	/* (non-Javadoc)
	 * @see za.co.sindi.jsonweb.jose.jwk.RSAJWK#getPublicExponent()
	 */
	public Base64URLUInt getPublicExponent() {
		// TODO Auto-generated method stub
		return publicExponent;
	}
	
	public void setPublicExponent(Base64URLUInt exponent) {
		// TODO Auto-generated method stub
		this.publicExponent = exponent;
	}
}
