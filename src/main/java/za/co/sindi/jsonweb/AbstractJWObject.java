/**
 * 
 */
package za.co.sindi.jsonweb;

/**
 * @author Bienfait Sindi
 * @since 05 April 2016
 *
 */
public abstract class AbstractJWObject implements JWObject {

	/* (non-Javadoc)
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		try {
			return toJSONObject().toString();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			throw new RuntimeException(e);
		}
	}
}
