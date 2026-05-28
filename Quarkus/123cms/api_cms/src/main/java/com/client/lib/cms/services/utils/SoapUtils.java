package com.client.lib.cms.services.utils;

import org.w3c.dom.Document;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.Marshaller;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.soap.MessageFactory;
import javax.xml.soap.SOAPBody;
import javax.xml.soap.SOAPException;
import javax.xml.soap.SOAPMessage;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.StringWriter;

public class SoapUtils {
    public final static String soapMessageToString(SOAPMessage soapMessage){
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            soapMessage.writeTo(byteArrayOutputStream);
        } catch (SOAPException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
        String data = new String(byteArrayOutputStream.toByteArray());
        return data;
    }

    public final String documentToString(Document document){
        DOMSource domSource = new DOMSource(document);
        StringWriter writer = new StringWriter();
        StreamResult result = new StreamResult(writer);
        TransformerFactory tf = TransformerFactory.newInstance();
        try {
            Transformer transformer = tf.newTransformer();
            transformer.transform(domSource, result);
        } catch (TransformerException e) {
            e.printStackTrace();
        }
        return writer.toString();
    }

    public final static SOAPMessage createSOAPRequest(Object objectRequest) throws Exception{
        Document document = DocumentBuilderFactory.newInstance().newDocumentBuilder().newDocument();
        JAXBContext jaxbContext = JAXBContext.newInstance(objectRequest.getClass());
        Marshaller marshaller = jaxbContext.createMarshaller();
        marshaller.marshal(objectRequest, document);

        MessageFactory messageFactory = MessageFactory.newInstance();
        SOAPMessage soapMessage = messageFactory.createMessage();

        SOAPBody soapBody = soapMessage.getSOAPBody();
        soapBody.addDocument(document);

        soapMessage.saveChanges();
        return soapMessage;
    }
}
