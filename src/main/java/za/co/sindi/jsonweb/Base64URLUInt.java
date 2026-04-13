/**
 * 
 */
package za.co.sindi.jsonweb;

import java.math.BigInteger;

import za.co.sindi.commons.utils.Strings;
import za.co.sindi.jsonweb.util.Base64URLUtils;

/**
 * @author Bienfait Sindi
 * @since 08 April 2016
 *
 */
public class Base64URLUInt implements Base64URL<BigInteger> {

	private BigInteger value;
	private String jsonValue;
	
	/**
	 * @param value
	 */
	public Base64URLUInt(BigInteger value) {
		super();
		this.value = value;
		if (value != null) {
			jsonValue = new String(Base64URLUtils.base64UrlEncode(value.toByteArray()));
		}
	}

	/**
	 * @param jsonValue
	 */
	public Base64URLUInt(String jsonValue) {
		super();
		this.jsonValue = jsonValue;
		if (!Strings.isNullOrEmpty(jsonValue)) {
			this.value = new BigInteger(1, Base64URLUtils.base64UrlDecode(jsonValue.getBytes()));
		}
	}

	/* (non-Javadoc)
	 * @see za.co.sindi.jsonweb.Value#getActualValue()
	 */
	public BigInteger getActualValue() {
		// TODO Auto-generated method stub
		return value;
	}

	/* (non-Javadoc)
	 * @see za.co.sindi.jsonweb.Value#getJSONValue()
	 */
	public String getJSONValue() {
		// TODO Auto-generated method stub
		return jsonValue;
	}
}
