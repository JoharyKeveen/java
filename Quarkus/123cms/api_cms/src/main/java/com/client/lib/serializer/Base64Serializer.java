package com.client.lib.serializer;

import com.client.lib.XMLRPCException;
import com.client.lib.XMLUtil;
import com.client.lib.base64.Base64;
import com.client.lib.xmlcreator.XmlElement;
import org.w3c.dom.Element;

/**
 *
 * @author OMA API
 */
public class Base64Serializer implements Serializer {

	public Object deserialize(Element content) throws XMLRPCException {
		return Base64.decode(XMLUtil.getOnlyTextContent(content.getChildNodes()));
	}

	public XmlElement serialize(Object object) {
		return XMLUtil.makeXmlTag(SerializerHandler.TYPE_BASE64,
				Base64.encode((Byte[])object));
	}

}