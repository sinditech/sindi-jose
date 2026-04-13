/**
 * 
 */
package za.co.sindi.jsonweb;

import za.co.sindi.commons.utils.Preconditions;
import za.co.sindi.jsonweb.json.JSONObject;

/**
 * @author Bienfait Sindi
 * @since 15 May 2017
 *
 */
public abstract class AbstractJWObjectReader<T extends JWObject> implements JWObjectReader<T> {

	/* (non-Javadoc)
	 * @see za.co.sindi.jsonweb.JWObjectReader#readObject(za.co.sindi.jsonweb.json.JSONObject)
	 */
	@Override
	public T readObject(JSONObject jsonObject) throws Exception {
		// TODO Auto-generated method stub
		Preconditions.checkArgument(jsonObject != null, "No JSON object was provided.");
//		Preconditions.checkState(jsonObject.containsKey(JOSEConstants.JOSE_HEADER_ALGORITHM) && !jsonObject.isNull(JOSEConstants.JOSE_HEADER_ALGORITHM), "No JOSE parameter '" + JOSEConstants.JOSE_HEADER_ALGORITHM + "' found.");
		
		return readObjectFully(jsonObject);
	}
	
	protected abstract T readObjectFully(JSONObject jsonObject) throws Exception;
}
