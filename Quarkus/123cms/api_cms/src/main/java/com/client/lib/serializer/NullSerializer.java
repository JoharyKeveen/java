package com.client.lib.serializer;


import com.client.lib.XMLRPCException;
import com.client.lib.xmlcreator.XmlElement;
import org.w3c.dom.Element;

/**
 *
 * @author OMA API
 */
public class NullSerializer implements Serializer {

	public Object deserialize(Element content) throws XMLRPCException {
		return null;
	}

	public XmlElement serialize(Object object) {
		return new XmlElement(SerializerHandler.TYPE_NULL);
	}

}