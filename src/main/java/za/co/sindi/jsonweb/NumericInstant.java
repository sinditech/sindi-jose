/**
 * 
 */
package za.co.sindi.jsonweb;

import java.time.Instant;

import za.co.sindi.commons.utils.Preconditions;

/**
 * @author Bienfait Sindi
 * @since 31 March 2016
 *
 */
public class NumericInstant implements Value<Instant, Long> {

	private Instant instant;
	
	/**
	 * @param date
	 */
	public NumericInstant(Instant instant) {
		super();
		Preconditions.checkArgument(instant != null, "An Instant is required, in UTC.");
		this.instant = instant;
	}
	
	/**
	 * @param millis
	 */
	public NumericInstant(long millis) {
		super();
		this.instant = Instant.ofEpochMilli(millis);
	}

	/* (non-Javadoc)
	 * @see za.co.sindi.jsonweb.Value#getActualValue()
	 */
	@Override
	public Instant getActualValue() {
		// TODO Auto-generated method stub
		return instant;
	}

	/* (non-Javadoc)
	 * @see za.co.sindi.jsonweb.Value#getJSONValue()
	 */
	@Override
	public Long getJSONValue() {
		// TODO Auto-generated method stub
		return instant.toEpochMilli();
	}
}
