package com.client.lib.serializer;

import fr.turri.jiso8601.Iso8601Deserializer;
import com.client.lib.XMLRPCException;
import com.client.lib.XMLUtil;
import com.client.lib.xmlcreator.XmlElement;
import org.w3c.dom.Element;

import java.text.SimpleDateFormat;

/**
 *
 * @author timroes
 */
public class DateTimeSerializer implements Serializer {
	private static final String DATETIME_FORMAT = "yyyyMMdd'T'HH:mm:ssZ";
	private static final SimpleDateFormat DATE_FORMATER = new SimpleDateFormat(DATETIME_FORMAT);
	

	/*public Object deserialize(Element content) throws XMLRPCException {
		try {
			DATE_FORMATER.setTimeZone(TimeZone.getTimeZone("UTC"));
			return DATE_FORMATER.parse(XMLUtil.getOnlyTextContent(content.getChildNodes()));
		} catch (ParseException ex) {
			throw new XMLRPCException("Unable to parse given date.", ex);
		}
	}*/
	@Override
	public Object deserialize(Element content) throws XMLRPCException {
		return deserialize(XMLUtil.getOnlyTextContent(content.getChildNodes()));
	}

	public Object deserialize(String dateStr) throws XMLRPCException {
		try {
			return Iso8601Deserializer.toDate(dateStr);
		} catch (Exception ex) {
			throw new XMLRPCException("Unable to parse given date.", ex);
		}
	}


	public XmlElement serialize(Object object) {
		return XMLUtil.makeXmlTag(SerializerHandler.TYPE_DATETIME,
				DATE_FORMATER.format(object));
	}

}
