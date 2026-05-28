package com.client.lib.serializer;

import com.client.lib.XMLRPCException;
import com.client.lib.XMLUtil;
import com.client.lib.xmlcreator.XmlElement;
import org.w3c.dom.Element;

/**
 *
 * @author OMA API
 */
class LongSerializer implements Serializer {

	public Object deserialize(Element content) throws XMLRPCException {
		return Long.parseLong(XMLUtil.getOnlyTextContent(content.getChildNodes()));
	}

	public XmlElement serialize(Object object) {
		return XMLUtil.makeXmlTag(SerializerHandler.TYPE_LONG,
				((Long)object).toString());
	}

}
