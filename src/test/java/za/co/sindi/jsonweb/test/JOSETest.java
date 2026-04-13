/**
 * 
 */
package za.co.sindi.jsonweb.test;

import java.security.NoSuchAlgorithmException;

import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;

import za.co.sindi.jsonweb.jose.JOSE;
import za.co.sindi.jsonweb.jose.MediaType;
import za.co.sindi.jsonweb.jose.jws.JWSAlgorithm;
import za.co.sindi.jsonweb.jose.jws.JWSException;
import za.co.sindi.jsonweb.jose.jws.JWSJOSEHeader;
import za.co.sindi.jsonweb.jose.jws.JWSObjectBuilder;
import za.co.sindi.jsonweb.jose.jws.JWSPayloads;
import za.co.sindi.jsonweb.jose.jws.impl.GeneralJWSJSONSerialization;
import za.co.sindi.jsonweb.jose.jws.impl.JWSCompactDeserialization;
import za.co.sindi.jsonweb.jose.jws.impl.JWSCompactSerialization;
import za.co.sindi.jsonweb.util.Base64URLUtils;
import za.co.sindi.jsonweb.util.Strings;

/**
 * @author Bienfait Sindi
 * @since 17 May 2017
 *
 */
public class JOSETest {

	public static final String PAYLOAD_STRING = "The true sign of intelligence is not knowledge but imagination.";
	
	public static void testJWSCompactNoneSerialization() throws JWSException {
		JWSAlgorithm algorithm = JWSAlgorithm.NONE;
		JWSObjectBuilder jwsBuilder = JOSE.createJWSObjectBuilder()
										  .setAlgorithm(algorithm)
										  .setType(MediaType.JWT);
		JWSJOSEHeader header = jwsBuilder.build();
		
		JWSCompactSerialization serializer = new JWSCompactSerialization();
//			serializer.setPayloadDetached(true);
		String serializedJws = serializer.serialize(header, JWSPayloads.newPayload(PAYLOAD_STRING), null);
		System.out.println(serializedJws);
		
		//Verify and deserialize
		JWSCompactDeserialization deserializer = new JWSCompactDeserialization();
		deserializer.deserialize(serializedJws, null);
		System.out.println("Payload: " + Strings.asUTF8String(deserializer.getUnsignedJwsPayload()));
	}
	
	public static void testJWSCompactSerialization() throws JWSException {
		try {
			JWSAlgorithm algorithm = JWSAlgorithm.HS256;
			JWSObjectBuilder jwsBuilder = JOSE.createJWSObjectBuilder()
											  .setAlgorithm(algorithm)
											  .setType(MediaType.JWT);
			JWSJOSEHeader header = jwsBuilder.build();
			KeyGenerator generator = KeyGenerator.getInstance(algorithm.getJcaAlgorithmName());
			generator.init(256);
			SecretKey key = generator.generateKey(); //new SecretKeySpec(Strings.toUTF8Bytes("secret"), algorithm.getJcaAlgorithmName());
			System.out.println(Strings.asASCIIString(Base64URLUtils.base64UrlEncode(key.getEncoded())));
			JWSCompactSerialization serializer = new JWSCompactSerialization();
//			serializer.setPayloadDetached(true);
			String serializedJws = serializer.serialize(header, JWSPayloads.newPayload(PAYLOAD_STRING), key);
			System.out.println(serializedJws);
			
			//Verify and deserialize
			JWSCompactDeserialization deserializer = new JWSCompactDeserialization(JWSPayloads.newPayload(PAYLOAD_STRING));
			deserializer.deserialize(serializedJws, key);
			System.out.println("Payload: " + Strings.asUTF8String(deserializer.getUnsignedJwsPayload()));
		} catch (NoSuchAlgorithmException e) {
			// TODO Auto-generated catch block
			throw new JWSException(e);
		}
	}
	
	public static void testJWSJSONSerialization() throws JWSException {
		try {
			JWSAlgorithm algorithm = JWSAlgorithm.HS256;
			JWSObjectBuilder jwsBuilder = JOSE.createJWSObjectBuilder()
											  .setAlgorithm(algorithm)
											  .setType(MediaType.JWT);
			JWSJOSEHeader header = jwsBuilder.build();
			KeyGenerator generator = KeyGenerator.getInstance(algorithm.getJcaAlgorithmName());
			generator.init(256);
			SecretKey key = generator.generateKey(); //new SecretKeySpec(Strings.toUTF8Bytes("secret"), algorithm.getJcaAlgorithmName());
			System.out.println(Strings.asASCIIString(Base64URLUtils.base64UrlEncode(key.getEncoded())));
			GeneralJWSJSONSerialization serializer = new GeneralJWSJSONSerialization(JWSPayloads.newPayload(PAYLOAD_STRING));
			String serializedJws = serializer.addSignature(header, null, key).serialize().toString();
			System.out.println(serializedJws);
			
			//Verify and deserialize
//			JWSCompactDeserialization deserializer = new JWSCompactDeserialization(JWSPayloads.newPayload(PAYLOAD_STRING));
//			deserializer.deserialize(serializedJws, key);
//			System.out.println("Payload: " + Strings.asUTF8String(deserializer.getUnsignedJwsPayload()));
		} catch (NoSuchAlgorithmException e) {
			// TODO Auto-generated catch block
			throw new JWSException(e);
		}
	}
	
	/**
	 * @param args
	 */
	public static void main(String[] args) {
		try {
			testJWSCompactNoneSerialization();
			System.out.println();
			testJWSCompactSerialization();
			System.out.println();
			testJWSJSONSerialization();
			System.out.println();
		} catch (JWSException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
