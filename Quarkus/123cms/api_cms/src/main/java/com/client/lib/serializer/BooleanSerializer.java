package com.client.lib.serializer;

import com.client.lib.XMLRPCException;
import com.client.lib.XMLUtil;
import com.client.lib.xmlcreator.XmlElement;
import org.w3c.dom.Element;

/**
 *
 * @author OMA API
 */
public class BooleanSerializer implements Serializer {

	public Object deserialize(Element content) throws XMLRPCException {
		return (XMLUtil.getOnlyTextContent(content.getChildNodes()).equals("1"))
				? Boolean.TRUE : Boolean.FALSE;
	}

	public XmlElement serialize(Object object) {
		return XMLUtil.makeXmlTag(SerializerHandler.TYPE_BOOLEAN,
				((Boolean)object == true) ? "1" : "0");
	}

}