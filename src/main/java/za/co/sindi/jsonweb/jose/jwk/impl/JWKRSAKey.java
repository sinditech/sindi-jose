/**
 * 
 */
package za.co.sindi.jsonweb.jose.jwk.impl;

import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.RSAPrivateCrtKeySpec;
import java.security.spec.RSAPublicKeySpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import za.co.sindi.commons.utils.Preconditions;
import za.co.sindi.jsonweb.Base64URLUInt;
import za.co.sindi.jsonweb.jose.jwk.AbstractRSAJWK;
import za.co.sindi.jsonweb.jose.jwk.JWKConstants;
import za.co.sindi.jsonweb.jose.jwk.PrivateJWK;
import za.co.sindi.jsonweb.jose.jwk.PublicJWK;
import za.co.sindi.jsonweb.jose.jwk.RSAPrivateJWK;
import za.co.sindi.jsonweb.jose.jwk.RSAPublicJWK;
import za.co.sindi.jsonweb.json.JSONObjectBuilder;

/**
 * @author Bienfait Sindi
 * @since 29 April 2016
 *
 */
public class JWKRSAKey extends AbstractRSAJWK implements RSAPublicJWK, RSAPrivateJWK, PublicJWK, PrivateJWK {
	
	private Base64URLUInt privateExponent;
	private Base64URLUInt firstPrimeFactor;
	private Base64URLUInt secondPrimeFactor;
	private Base64URLUInt firstFactorCRTExponent;
	private Base64URLUInt secondFactorCRTExponent;
	private Base64URLUInt firstCRTCoefficient;
	private List<OtherPrimesInfo> otherPrimes;

	/**
	 * 
	 */
	public JWKRSAKey() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	/* (non-Javadoc)
	 * @see za.co.sindi.jsonweb.jose.jwk.PrivateJWK#toJCAPrivateKey()
	 */
	@Override
	public PrivateKey toJCAPrivateKey() throws GeneralSecurityException {
		// TODO Auto-generated method stub
		Base64URLUInt modulus = getModulus();
		Base64URLUInt publicExponent = getPublicExponent();
		Base64URLUInt privateExponent = getPrivateExponent();
		Base64URLUInt primeP = getFirstPrimeFactor();
		Base64URLUInt primeQ = getSecondPrimeFactor();
		Base64URLUInt primeExponentP = getFirstFactorCRTExponent();
		Base64URLUInt primeExponentQ = getSecondFactorCRTExponent();
		Base64URLUInt crtCoefficient = getFirstCRTCoefficient();
		
		Preconditions.checkState(modulus != null, "JWK RSA modulus is required.");
		Preconditions.checkState(publicExponent != null, "JWK RSA public exponent is required.");
		Preconditions.checkState(privateExponent != null, "JWK RSA private exponent is required.");
		Preconditions.checkState(primeP != null, "JWK RSA first prime factor is required.");
		Preconditions.checkState(primeQ != null, "JWK RSA second prime factor is required.");
		Preconditions.checkState(primeExponentP != null, "JWK RSA first prime exponent is required.");
		Preconditions.checkState(primeExponentQ != null, "JWK RSA second exponent is required.");
		Preconditions.checkState(crtCoefficient != null, "JWK RSA CRT coefficient is required.");
		
		return KeyFactory.getInstance("RSA").generatePrivate(new RSAPrivateCrtKeySpec(modulus.getActualValue(), publicExponent.getActualValue(), privateExponent.getActualValue(), primeP.getActualValue(), primeQ.getActualValue(), primeExponentP.getActualValue(), primeExponentQ.getActualValue(), crtCoefficient.getActualValue()));
	}

	/* (non-Javadoc)
	 * @see za.co.sindi.jsonweb.jose.jwk.PublicJWK#toJCAPublicKey()
	 */
	@Override
	public PublicKey toJCAPublicKey() throws GeneralSecurityException {
		// TODO Auto-generated method stub
		Base64URLUInt modulus = getModulus();
		Base64URLUInt publicExponent = getPublicExponent();
		Preconditions.checkState(modulus != null, "JWK RSA modulus is required.");
		Preconditions.checkState(publicExponent != null, "JWK RSA public exponent is required.");
		
		return KeyFactory.getInstance("RSA").generatePublic(new RSAPublicKeySpec(modulus.getActualValue(), publicExponent.getActualValue()));
	}

	/* (non-Javadoc)
	 * @see za.co.sindi.jsonweb.jose.jwk.RSAPrivateJWK#getPrivateExponent()
	 */
	@Override
	public Base64URLUInt getPrivateExponent() {
		// TODO Auto-generated method stub
		return privateExponent;
	}
	
	public void setPrivateExponent(Base64URLUInt privateExponent) {
		// TODO Auto-generated method stub
		this.privateExponent = privateExponent;
	}

	/* (non-Javadoc)
	 * @see za.co.sindi.jsonweb.jose.jwk.RSAPrivateJWK#getFirstPrimeFactor()
	 */
	@Override
	public Base64URLUInt getFirstPrimeFactor() {
		// TODO Auto-generated method stub
//		return (Base64URLUInt) getParameter(JOSEConstants.RSA_PARAM_FIRST_PRIME_FACTOR);
		return firstPrimeFactor;
	}
	
	public void setFirstPrimeFactor(Base64URLUInt firstPrimeFactor) {
		// TODO Auto-generated method stub
		this.firstPrimeFactor = firstPrimeFactor;
	}

	/* (non-Javadoc)
	 * @see za.co.sindi.jsonweb.jose.jwk.RSAPrivateJWK#getSecondPrimeFactor()
	 */
	@Override
	public Base64URLUInt getSecondPrimeFactor() {
		// TODO Auto-generated method stub
		return secondPrimeFactor;
	}
	
	public void setSecondPrimeFactor(Base64URLUInt secondPrimeFactor) {
		// TODO Auto-generated method stub
		this.secondPrimeFactor = secondPrimeFactor;
	}

	/* (non-Javadoc)
	 * @see za.co.sindi.jsonweb.jose.jwk.RSAPrivateJWK#getFirstFactorCRTExponent()
	 */
	@Override
	public Base64URLUInt getFirstFactorCRTExponent() {
		// TODO Auto-generated method stub
		return firstFactorCRTExponent;
	}
	
	public void setFirstFactorCRTExponent(Base64URLUInt firstFactorCRTExponent) {
		// TODO Auto-generated method stub
		this.firstFactorCRTExponent = firstFactorCRTExponent;
	}

	/* (non-Javadoc)
	 * @see za.co.sindi.jsonweb.jose.jwk.RSAPrivateJWK#getSecondFactorCRTExponent()
	 */
	@Override
	public Base64URLUInt getSecondFactorCRTExponent() {
		// TODO Auto-generated method stub
		return secondFactorCRTExponent;
	}
	
	public void setSecondFactorCRTExponent(Base64URLUInt secondFactorCRTExponent) {
		// TODO Auto-generated method stub
		this.secondFactorCRTExponent = secondFactorCRTExponent;
	}

	/* (non-Javadoc)
	 * @see za.co.sindi.jsonweb.jose.jwk.RSAPrivateJWK#getFirstCRTCoefficient()
	 */
	@Override
	public Base64URLUInt getFirstCRTCoefficient() {
		// TODO Auto-generated method stub
		return firstCRTCoefficient;
	}
	
	public void setFirstCRTCoefficient(Base64URLUInt firstCRTCoefficient) {
		// TODO Auto-generated method stub
		this.firstCRTCoefficient = firstCRTCoefficient;
	}

	/* (non-Javadoc)
	 * @see za.co.sindi.jsonweb.jose.jwk.RSAPrivateJWK#getOtherPrimes()
	 */
	@Override
	public OtherPrimesInfo[] getOtherPrimes() {
		// TODO Auto-generated method stub
		if (otherPrimes != null) {
			return otherPrimes.toArray(new OtherPrimesInfo[otherPrimes.size()]);
		}
		
		return null;
	}
	
	public void setOtherPrimes(OtherPrimesInfo[] otherPrimes) {
		// TODO Auto-generated method stub
		if (otherPrimes != null) {
			if (this.otherPrimes == null) {
				this.otherPrimes = new ArrayList<OtherPrimesInfo>();
				this.otherPrimes.addAll(Arrays.asList(otherPrimes));
			}
		}
	}

	/* (non-Javadoc)
	 * @see za.co.sindi.jsonweb.jose.jwk.AbstractRSAJWK#populateJSONObject(za.co.sindi.jsonweb.json.JSONObjectBuilder)
	 */
	@Override
	protected void populateJSONObject(JSONObjectBuilder jsonObjectBuilder) {
		// TODO Auto-generated method stub
		super.populateJSONObject(jsonObjectBuilder);
		if (privateExponent != null) {
			jsonObjectBuilder.add(JWKConstants.RSA_PARAM_EXPONENT_PRIVATE, getPrivateExponent().getJSONValue());
			jsonObjectBuilder.add(JWKConstants.RSA_PARAM_FIRST_PRIME_FACTOR, getFirstPrimeFactor().getJSONValue());
			jsonObjectBuilder.add(JWKConstants.RSA_PARAM_SECOND_PRIME_FACTOR, getSecondPrimeFactor().getJSONValue());
			jsonObjectBuilder.add(JWKConstants.RSA_PARAM_FIRST_FACTOR_CRT_EXPONENT, getFirstFactorCRTExponent().getJSONValue());
			jsonObjectBuilder.add(JWKConstants.RSA_PARAM_SECOND_FACTOR_CRT_EXPONENT, getSecondFactorCRTExponent().getJSONValue());
			jsonObjectBuilder.add(JWKConstants.RSA_PARAM_FIRST_FACTOR_CRT_EXPONENT, getFirstCRTCoefficient().getJSONValue());
		}
	}
}
