/**
 * 
 */
package za.co.sindi.jsonweb.jose.jwk;

import za.co.sindi.jsonweb.Base64URLBytes;
import za.co.sindi.jsonweb.json.JSONObjectBuilder;

/**
 * @author Bienfait Sindi
 * @since 28 April 2016
 *
 */
public abstract class AbstractSymmetricJWK extends AbstractJWK implements SymmetricJWK {

	private Base64URLBytes keyValue;
	
	/**
	 * 
	 */
	protected AbstractSymmetricJWK() {
		super(KeyType.OCT);
	}
	
	public void setKeyValue(Base64URLBytes keyValue) {
//		setParameter(JOSEConstants.OCT_PARAM_KEY_VALUE, keyValue);
		this.keyValue = keyValue;
	}

	/* (non-Javadoc)
	 * @see za.co.sindi.jsonweb.jose.jwk.SymmetricJWK#getKeyValue()
	 */
	public Base64URLBytes getKeyValue() {
		// TODO Auto-generated method stub
		return keyValue;
	}
	
	/* (non-Javadoc)
	 * @see za.co.sindi.jsonweb.jose.jwk.AbstractJWK#populateJSONObject(za.co.sindi.jsonweb.json.JSONObjectBuilder)
	 */
	@Override
	protected void populateJSONObject(JSONObjectBuilder jsonObjectBuilder) {
		// TODO Auto-generated method stub
		jsonObjectBuilder.add(JWKConstants.OCT_PARAM_KEY_VALUE, getKeyValue().getJSONValue());
	}
}
