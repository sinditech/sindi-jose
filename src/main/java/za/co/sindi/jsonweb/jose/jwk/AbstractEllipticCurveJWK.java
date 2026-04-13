/**
 * 
 */
package za.co.sindi.jsonweb.jose.jwk;

import za.co.sindi.jsonweb.Base64URLUInt;
import za.co.sindi.jsonweb.json.JSONObjectBuilder;

/**
 * @author Bienfait Sindi
 * @since 22 April 2016
 *
 */
public abstract class AbstractEllipticCurveJWK extends AbstractJWK implements EllipticCurveJWK {

	private ECCurve curve;
	private Base64URLUInt coordinateX;
	
	/**
	 * 
	 */
	protected AbstractEllipticCurveJWK() {
		super(KeyType.EC);
		// TODO Auto-generated constructor stub
	}

	/* (non-Javadoc)
	 * @see za.co.sindi.jsonweb.jose.jwk.AbstractJWK#populateJSONObject(za.co.sindi.jsonweb.json.JSONObjectBuilder)
	 */
	@Override
	protected void populateJSONObject(JSONObjectBuilder jsonObjectBuilder) {
		// TODO Auto-generated method stub
		jsonObjectBuilder.add(JWKConstants.EC_PARAM_CURVE, getCurve().toString());
		jsonObjectBuilder.add(JWKConstants.EC_PARAM_X_COORDINATE, getCoordinateX().getJSONValue());
	}

	/* (non-Javadoc)
	 * @see za.co.sindi.jsonweb.jose.jwk.EllipticCurveJWK#getCurve()
	 */
	public ECCurve getCurve() {
		// TODO Auto-generated method stub
		return curve;
	}
	
	public void setCurve(ECCurve curve) {
		// TODO Auto-generated method stub
		this.curve = curve;
	}

	/* (non-Javadoc)
	 * @see za.co.sindi.jsonweb.jose.jwk.EllipticCurveJWK#getCorordinateX()
	 */
	public Base64URLUInt getCoordinateX() {
		// TODO Auto-generated method stub
		return coordinateX;
	}
	
	public void setCoordinateX(Base64URLUInt coordinateX) {
		// TODO Auto-generated method stub
		this.coordinateX = coordinateX;
	}
}
