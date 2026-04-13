/**
 * 
 */
package za.co.sindi.jsonweb.jose.jwk.impl;

import java.security.AlgorithmParameters;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.ECPrivateKeySpec;
import java.security.spec.ECPublicKeySpec;

import za.co.sindi.commons.utils.Preconditions;
import za.co.sindi.jsonweb.Base64URLUInt;
import za.co.sindi.jsonweb.jose.jwk.AbstractEllipticCurveJWK;
import za.co.sindi.jsonweb.jose.jwk.ECCurve;
import za.co.sindi.jsonweb.jose.jwk.EllipticCurveJWK;
import za.co.sindi.jsonweb.jose.jwk.EllipticCurvePrivateJWK;
import za.co.sindi.jsonweb.jose.jwk.EllipticCurvePublicJWK;
import za.co.sindi.jsonweb.jose.jwk.JCAECGenParameterSpecs;
import za.co.sindi.jsonweb.jose.jwk.JWK;
import za.co.sindi.jsonweb.jose.jwk.JWKConstants;
import za.co.sindi.jsonweb.jose.jwk.PrivateJWK;
import za.co.sindi.jsonweb.jose.jwk.PublicJWK;
import za.co.sindi.jsonweb.json.JSONObjectBuilder;

/**
 * @author Bienfait Sindi
 * @since 18 April 2016
 *
 */
public class JWKEllipticCurveKey extends AbstractEllipticCurveJWK implements EllipticCurvePublicJWK, EllipticCurvePrivateJWK, EllipticCurveJWK, PublicJWK, PrivateJWK, JWK {
	
	private Base64URLUInt coordinateY;
	private Base64URLUInt privateKey;
	
	/**
	 * 
	 */
	public JWKEllipticCurveKey() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	/* (non-Javadoc)
	 * @see za.co.sindi.jsonweb.jose.jwk.EllipticCurvePublicJWK#getCoordinateY()
	 */
	@Override
	public Base64URLUInt getCoordinateY() {
		// TODO Auto-generated method stub
		return coordinateY;
	}
	
	public void setCoordinateY(Base64URLUInt coordinateY) {
		// TODO Auto-generated method stub
		this.coordinateY = coordinateY;
	}
	
	/* (non-Javadoc)
	 * @see za.co.sindi.jsonweb.jose.jwk.EllipticCurvePrivateJWK#getPrivateKey()
	 */
	@Override
	public Base64URLUInt getPrivateKey() {
		// TODO Auto-generated method stub
		return privateKey;
	}

	public void setPrivateKey(Base64URLUInt privateKey) {
		// TODO Auto-generated method stub
		this.privateKey = privateKey;
	}

	/* (non-Javadoc)
	 * @see za.co.sindi.jsonweb.jose.jwk.PublicJWK#toJCAPublicKey()
	 */
	@Override
	public PublicKey toJCAPublicKey() throws GeneralSecurityException {
		// TODO Auto-generated method stub
		ECCurve curve = getCurve();
		Base64URLUInt coordinateX = getCoordinateX();
		Base64URLUInt coordinateY = getCoordinateY();
		Preconditions.checkState(curve != null, "Elliptic Curve ECCurve is required.");
		Preconditions.checkState(coordinateX != null, "Elliptic Curve point X is required.");
		Preconditions.checkState(coordinateY != null, "Elliptic Curve point Y is required.");
		
		AlgorithmParameters algorithmParameters = AlgorithmParameters.getInstance("EC", "SunEC");
		algorithmParameters.init(JCAECGenParameterSpecs.getECGenParameterSpec(curve));
		ECParameterSpec ecParameter = algorithmParameters.getParameterSpec(ECParameterSpec.class);
		ECPublicKeySpec publicKeySpec = new ECPublicKeySpec(new ECPoint(coordinateX.getActualValue(), coordinateY.getActualValue()), ecParameter);
		KeyFactory keyFactory = KeyFactory.getInstance("EC");
		return keyFactory.generatePublic(publicKeySpec);
	}

	/* (non-Javadoc)
	 * @see za.co.sindi.jsonweb.jose.jwk.PrivateJWK#toJCAPrivateKey()
	 */
	@Override
	public PrivateKey toJCAPrivateKey() throws GeneralSecurityException {
		// TODO Auto-generated method stub
		ECCurve curve = getCurve();
		Base64URLUInt privateKey = getPrivateKey();
		Preconditions.checkState(curve != null, "Elliptic Curve ECCurve is required.");
		Preconditions.checkState(privateKey != null, "Elliptic Curve private key is required.");
		
		AlgorithmParameters algorithmParameters = AlgorithmParameters.getInstance("EC", "SunEC");
		algorithmParameters.init(JCAECGenParameterSpecs.getECGenParameterSpec(curve));
		ECParameterSpec ecParameter = algorithmParameters.getParameterSpec(ECParameterSpec.class);
		ECPrivateKeySpec privateKeySpec = new ECPrivateKeySpec(privateKey.getActualValue(), ecParameter);
		KeyFactory keyFactory = KeyFactory.getInstance("EC");
		return keyFactory.generatePrivate(privateKeySpec);
	}

	/* (non-Javadoc)
	 * @see za.co.sindi.jsonweb.jose.jwk.AbstractEllipticCurveJWK#populateJSONObject(za.co.sindi.jsonweb.json.JSONObjectBuilder)
	 */
	@Override
	protected void populateJSONObject(JSONObjectBuilder jsonObjectBuilder) {
		// TODO Auto-generated method stub
		super.populateJSONObject(jsonObjectBuilder);
		jsonObjectBuilder.add(JWKConstants.EC_PARAM_Y_COORDINATE, getCoordinateY().getJSONValue());
		Base64URLUInt privateKey = getPrivateKey();
		if (privateKey != null) {
			jsonObjectBuilder.add(JWKConstants.EC_PARAM_ECC_PRIVATE_KEY, privateKey.getJSONValue());
		}
	}
}
