/**
 * 
 */
package za.co.sindi.jsonweb.jose.jwk.impl;

import za.co.sindi.commons.utils.Preconditions;
import za.co.sindi.jsonweb.AbstractJWObjectReader;
import za.co.sindi.jsonweb.Base64URLBytes;
import za.co.sindi.jsonweb.Base64URLUInt;
import za.co.sindi.jsonweb.jose.JOSE;
import za.co.sindi.jsonweb.jose.jwk.AbstractJWKObjectReader;
import za.co.sindi.jsonweb.jose.jwk.ECCurve;
import za.co.sindi.jsonweb.jose.jwk.EllipticCurveJWK;
import za.co.sindi.jsonweb.jose.jwk.EllipticCurveJWKObjectBuilder;
import za.co.sindi.jsonweb.jose.jwk.JWK;
import za.co.sindi.jsonweb.jose.jwk.JWKConstants;
import za.co.sindi.jsonweb.jose.jwk.JWKObjectReader;
import za.co.sindi.jsonweb.jose.jwk.KeyType;
import za.co.sindi.jsonweb.jose.jwk.RSAJWK;
import za.co.sindi.jsonweb.jose.jwk.RSAJWKObjectBuilder;
import za.co.sindi.jsonweb.jose.jwk.SymmetricJWK;
import za.co.sindi.jsonweb.jose.jwk.SymmetricJWKObjectBuilder;
import za.co.sindi.jsonweb.json.JSONObject;

/**
 * @author Bienfait Sindi
 * @since 26 July 2017
 *
 */
public class DefaultJWKObjectReader extends AbstractJWObjectReader<JWK> implements JWKObjectReader<JWK> {

	/* (non-Javadoc)
	 * @see za.co.sindi.jsonweb.AbstractJWObjectReader#readObjectFully(za.co.sindi.jsonweb.json.JSONObject)
	 */
	@Override
	protected JWK readObjectFully(JSONObject jsonObject) throws Exception {
		// TODO Auto-generated method stub
		Preconditions.checkSate(jsonObject.containsKey(JWKConstants.JWK_KEY_TYPE) && !jsonObject.isNull(JWKConstants.JWK_KEY_TYPE), "Unrecognisable JSON Object");
		JWKObjectReader<? extends JWK> jwkObjectReader = null;
		String keyTypeStr = jsonObject.getString(JWKConstants.JWK_KEY_TYPE);
		KeyType keyType = KeyType.of(keyTypeStr);
		if (keyType == KeyType.EC) {
			jwkObjectReader = new EllipticCurveJWKObjectReader(); // JOSE.createEllipticCurveJWKObjectReader();
		} else if (keyType == KeyType.OCT) {
			jwkObjectReader = new SymmetricJWKObjectReader(); // JOSE.createSymmetricJWKObjectReader();
		} else if (keyType == KeyType.RSA) {
			jwkObjectReader = new RSAJWKObjectReader(); // JOSE.createRSAJWKObjectReader();
		}
		
		Preconditions.checkState(jwkObjectReader != null, "Unable to find JWK of key type '" + keyTypeStr + "'.");
		return jwkObjectReader.readObject(jsonObject);
	}
	
	/**
	 * @author Bienfait Sindi
	 * @since 25 May 2017
	 *
	 */
	private static class EllipticCurveJWKObjectReader extends AbstractJWKObjectReader<EllipticCurveJWK, EllipticCurveJWKObjectBuilder> implements JWKObjectReader<EllipticCurveJWK> {

		/* (non-Javadoc)
		 * @see za.co.sindi.jsonweb.jose.jwk.AbstractJWKObjectReader#createJWKObjectBuilder()
		 */
		@Override
		protected EllipticCurveJWKObjectBuilder createJWKObjectBuilder() {
			// TODO Auto-generated method stub
			return JOSE.createEllipticCurveJWKObjectBuilder();
		}

		/* (non-Javadoc)
		 * @see za.co.sindi.jsonweb.jose.jwk.AbstractJWKObjectReader#build(za.co.sindi.jsonweb.jose.jwk.JWKObjectBuilder, za.co.sindi.jsonweb.json.JSONObject)
		 */
		@Override
		protected void build(EllipticCurveJWKObjectBuilder jwkObjectBuilder, JSONObject jsonObject) throws Exception {
			// TODO Auto-generated method stub
			Preconditions.checkState(jsonObject.containsKey(JWKConstants.EC_PARAM_CURVE) && !jsonObject.isNull(JWKConstants.EC_PARAM_CURVE), "No JWK Elliptic Curve parameter '" + JWKConstants.EC_PARAM_CURVE + "' found.");
			Preconditions.checkState(jsonObject.containsKey(JWKConstants.EC_PARAM_X_COORDINATE) && !jsonObject.isNull(JWKConstants.EC_PARAM_X_COORDINATE), "No JWK Elliptic Curve parameter '" + JWKConstants.EC_PARAM_X_COORDINATE + "' found.");
//			Preconditions.checkState(jsonObject.containsKey(JWKConstants.EC_PARAM_Y_COORDINATE) && !jsonObject.isNull(JOSEConstants.EC_PARAM_Y_COORDINATE), "No JWK Elliptic Curve parameter '" + JOSEConstants.EC_PARAM_Y_COORDINATE + "' found.");
			
			jwkObjectBuilder.setCurve(ECCurve.of(jsonObject.getString(JWKConstants.EC_PARAM_CURVE)));
			jwkObjectBuilder.setCoordinateX(new Base64URLUInt(jsonObject.getString(JWKConstants.EC_PARAM_X_COORDINATE)));
			if (jsonObject.containsKey(JWKConstants.EC_PARAM_Y_COORDINATE) && !jsonObject.isNull(JWKConstants.EC_PARAM_Y_COORDINATE)) {
				jwkObjectBuilder.setCoordinateY(new Base64URLUInt(jsonObject.getString(JWKConstants.EC_PARAM_Y_COORDINATE)));
			}
			
			if (jsonObject.containsKey(JWKConstants.EC_PARAM_ECC_PRIVATE_KEY) && !jsonObject.isNull(JWKConstants.EC_PARAM_ECC_PRIVATE_KEY)) {
				jwkObjectBuilder.setPrivateKey(new Base64URLUInt(jsonObject.getString(JWKConstants.EC_PARAM_ECC_PRIVATE_KEY)));
			}
		}
	}
	
	/**
	 * @author Bienfait Sindi
	 * @since 25 May 2017
	 *
	 */
	private static class RSAJWKObjectReader extends AbstractJWKObjectReader<RSAJWK, RSAJWKObjectBuilder> implements JWKObjectReader<RSAJWK> {

		/* (non-Javadoc)
		 * @see za.co.sindi.jsonweb.jose.jwk.AbstractJWKObjectReader#createJWKObjectBuilder()
		 */
		@Override
		protected RSAJWKObjectBuilder createJWKObjectBuilder() {
			// TODO Auto-generated method stub
			return JOSE.createRSAJWKObjectBuilder();
		}

		/* (non-Javadoc)
		 * @see za.co.sindi.jsonweb.jose.jwk.AbstractJWKObjectReader#build(za.co.sindi.jsonweb.jose.jwk.JWKObjectBuilder, za.co.sindi.jsonweb.json.JSONObject)
		 */
		@Override
		protected void build(RSAJWKObjectBuilder jwkObjectBuilder, JSONObject jsonObject) throws Exception {
			// TODO Auto-generated method stub
			Preconditions.checkState(jsonObject.containsKey(JWKConstants.RSA_PARAM_MODULUS) && !jsonObject.isNull(JWKConstants.RSA_PARAM_MODULUS), "No JWK RSA parameter '" + JWKConstants.RSA_PARAM_MODULUS + "' found.");
			Preconditions.checkState(jsonObject.containsKey(JWKConstants.RSA_PARAM_MODULUS) && !jsonObject.isNull(JWKConstants.RSA_PARAM_EXPONENT_PUBLIC), "No RSA Curve parameter '" + JWKConstants.RSA_PARAM_EXPONENT_PUBLIC + "' found.");
			
			jwkObjectBuilder.setModulus(new Base64URLUInt(jsonObject.getString(JWKConstants.RSA_PARAM_MODULUS)));
			jwkObjectBuilder.setPublicExponent(new Base64URLUInt(jsonObject.getString(JWKConstants.RSA_PARAM_EXPONENT_PUBLIC)));
			
			if (jsonObject.containsKey(JWKConstants.RSA_PARAM_EXPONENT_PRIVATE) && !jsonObject.isNull(JWKConstants.RSA_PARAM_EXPONENT_PRIVATE)) {
				jwkObjectBuilder.setPrivateExponent(new Base64URLUInt(jsonObject.getString(JWKConstants.RSA_PARAM_EXPONENT_PRIVATE)));
				
				Preconditions.checkState(jsonObject.containsKey(JWKConstants.RSA_PARAM_FIRST_PRIME_FACTOR) && !jsonObject.isNull(JWKConstants.RSA_PARAM_FIRST_PRIME_FACTOR), "JWK RSA key requires the '" + JWKConstants.RSA_PARAM_FIRST_PRIME_FACTOR + "' parameter.");
				jwkObjectBuilder.setFirstPrimeFactor(new Base64URLUInt(jsonObject.getString(JWKConstants.RSA_PARAM_FIRST_PRIME_FACTOR)));
				
				Preconditions.checkState(jsonObject.containsKey(JWKConstants.RSA_PARAM_SECOND_PRIME_FACTOR) && !jsonObject.isNull(JWKConstants.RSA_PARAM_SECOND_PRIME_FACTOR), "JWK RSA key requires the '" + JWKConstants.RSA_PARAM_SECOND_PRIME_FACTOR + "' parameter.");
				jwkObjectBuilder.setSecondPrimeFactor(new Base64URLUInt(jsonObject.getString(JWKConstants.RSA_PARAM_SECOND_PRIME_FACTOR)));
				
				Preconditions.checkState(jsonObject.containsKey(JWKConstants.RSA_PARAM_FIRST_FACTOR_CRT_EXPONENT) && !jsonObject.isNull(JWKConstants.RSA_PARAM_FIRST_FACTOR_CRT_EXPONENT), "JWK RSA key requires the '" + JWKConstants.RSA_PARAM_FIRST_FACTOR_CRT_EXPONENT + "' parameter.");
				jwkObjectBuilder.setFirstFactorCRTExponent(new Base64URLUInt(jsonObject.getString(JWKConstants.RSA_PARAM_FIRST_FACTOR_CRT_EXPONENT)));
				
				Preconditions.checkState(jsonObject.containsKey(JWKConstants.RSA_PARAM_SECOND_FACTOR_CRT_EXPONENT) && !jsonObject.isNull(JWKConstants.RSA_PARAM_SECOND_FACTOR_CRT_EXPONENT), "JWK RSA key requires the '" + JWKConstants.RSA_PARAM_SECOND_FACTOR_CRT_EXPONENT + "' parameter.");
				jwkObjectBuilder.setSecondFactorCRTExponent(new Base64URLUInt(jsonObject.getString(JWKConstants.RSA_PARAM_SECOND_FACTOR_CRT_EXPONENT)));
				
				Preconditions.checkState(jsonObject.containsKey(JWKConstants.RSA_PARAM_FIRST_FACTOR_CRT_EXPONENT) && !jsonObject.isNull(JWKConstants.RSA_PARAM_FIRST_FACTOR_CRT_EXPONENT), "JWK RSA key requires the '" + JWKConstants.RSA_PARAM_FIRST_FACTOR_CRT_EXPONENT + "' parameter.");
				jwkObjectBuilder.setFirstCRTCoefficient(new Base64URLUInt(jsonObject.getString(JWKConstants.RSA_PARAM_FIRST_FACTOR_CRT_EXPONENT)));
			}
		}
	}
	
	/**
	 * @author Bienfait Sindi
	 * @since 25 May 2017
	 *
	 */
	private static class SymmetricJWKObjectReader extends AbstractJWKObjectReader<SymmetricJWK, SymmetricJWKObjectBuilder> implements JWKObjectReader<SymmetricJWK> {

		/* (non-Javadoc)
		 * @see za.co.sindi.jsonweb.jose.jwk.AbstractJWKObjectReader#createJWKObjectBuilder()
		 */
		@Override
		protected SymmetricJWKObjectBuilder createJWKObjectBuilder() {
			// TODO Auto-generated method stub
			return JOSE.createSymmetricJWKObjectBuilder();
		}

		/* (non-Javadoc)
		 * @see za.co.sindi.jsonweb.jose.jwk.AbstractJWKObjectReader#build(za.co.sindi.jsonweb.jose.jwk.JWKObjectBuilder, za.co.sindi.jsonweb.json.JSONObject)
		 */
		@Override
		protected void build(SymmetricJWKObjectBuilder jwkObjectBuilder, JSONObject jsonObject) throws Exception {
			// TODO Auto-generated method stub
			Preconditions.checkState(jsonObject.containsKey(JWKConstants.OCT_PARAM_KEY_VALUE) && !jsonObject.isNull(JWKConstants.OCT_PARAM_KEY_VALUE), "JWK Symmetric key value '" + JWKConstants.OCT_PARAM_KEY_VALUE + "' is null or doesn't exist.");
			jwkObjectBuilder.setKeyValue(new Base64URLBytes(jsonObject.getString(JWKConstants.OCT_PARAM_KEY_VALUE)));
		}
	}
}
