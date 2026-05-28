package com.client.lib.cms.services.utils;

import com.client.lib.ericsson.ws_cil_5.sessionchange.SessionChangeRequest;
import com.client.lib.ericsson.ws_cil_5.sessionchange.ValuesListpartRequest;
import com.client.lib.ericsson.ws_cil_5.sessionchange.ValuesRequest;
import org.w3c.dom.Document;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.Marshaller;
import javax.xml.bind.UnmarshalException;
import javax.xml.bind.Unmarshaller;
import javax.xml.namespace.QName;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.soap.*;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.StringWriter;

public final class SoapService {

    private final String A(SOAPMessage soapMessage){
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            soapMessage.writeTo(byteArrayOutputStream);
        } catch (SOAPException | IOException e) {
            e.printStackTrace();
        }
        return byteArrayOutputStream.toString();
    }

    private final String documentToString(Document document){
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

    private final SOAPMessage createSOAPRequest(Object objectRequest,String serviceUrl,String sessionUrl, String cmsUser, String cmsPassword) throws Exception {
        Document document = DocumentBuilderFactory.newInstance().newDocumentBuilder().newDocument();
        JAXBContext jaxbContext = JAXBContext.newInstance(objectRequest.getClass());
        Marshaller marshaller = jaxbContext.createMarshaller();
        marshaller.marshal(objectRequest, document);
        MessageFactory messageFactory = MessageFactory.newInstance();
        SOAPMessage soapMessage = messageFactory.createMessage();
        SOAPPart soapPart = soapMessage.getSOAPPart();
        SOAPEnvelope envelope = soapPart.getEnvelope();
        envelope.addNamespaceDeclaration("con", serviceUrl);
        envelope.addNamespaceDeclaration("ses", sessionUrl);
        SOAPBody soapBody = envelope.getBody();
        soapBody.addDocument(document);
        SOAPHeader soapHeader = envelope.getHeader();

        SOAPElement security = soapHeader.addChildElement("Security", "wsse", "http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd");
        SOAPElement usernameToken = security.addChildElement("UsernameToken", "wsse");
        usernameToken.addAttribute(new QName("xmlns:wsu"), "http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-utility-1.0.xsd");
        SOAPElement username = usernameToken.addChildElement("Username", "wsse");
        username.addTextNode(cmsUser);
        SOAPElement password = usernameToken.addChildElement("Password", "wsse");
        password.setAttribute("Type", "http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-username-token-profile-1.0#PasswordText");
        password.addTextNode(cmsPassword);

        soapMessage.saveChanges();

        return soapMessage;
    }

    protected final Object CallSOAPRequest(Object objectRequest,Class classResponse,String serviceUrl,String sessionUrl, String CMSUrl, String cmsUser, String cmsPassword) throws Exception {
        SOAPConnectionFactory soapConnectionFactory = SOAPConnectionFactory.newInstance();
        SOAPConnection soapConnection = soapConnectionFactory.createConnection();

        SOAPMessage soapResponse = soapConnection.call(createSOAPRequest(objectRequest,serviceUrl,sessionUrl, cmsUser, cmsPassword), CMSUrl);
        soapConnection.close();

        JAXBContext jaxbContext =  JAXBContext.newInstance(classResponse);
        Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();
        Document document = soapResponse.getSOAPBody().extractContentAsDocument();

        Object object = unmarshaller.unmarshal(document);
        return object;
    }

    protected final void CallSOAPRequest(Object objectRequest,String serviceUrl,String sessionUrl, String CMSUrl, String cmsUser, String cmsPassword) throws Exception,UnmarshalException {
        SOAPConnectionFactory soapConnectionFactory = SOAPConnectionFactory.newInstance();
        SOAPConnection soapConnection = soapConnectionFactory.createConnection();

        SOAPMessage soapResponse = soapConnection.call(createSOAPRequest(objectRequest,serviceUrl,sessionUrl, cmsUser, cmsPassword), CMSUrl);

        soapConnection.close();
    }

    public final static Object Call(Object objectRequest,Class classResponse,String serviceUrl,String sessionUrl, String CMSUrl, String cmsUser, String cmsPassword) throws Exception {
        SoapService soapService = new SoapService();
        return soapService.CallSOAPRequest(objectRequest,classResponse,serviceUrl,sessionUrl, CMSUrl, cmsUser,cmsPassword);
    }

    public final static void Call(Object objectRequest,String serviceUrl,String sessionUrl, String CMSUrl, String cmsUser, String cmsPassword) throws Exception {
        SoapService soapService = new SoapService();
        soapService.CallSOAPRequest(objectRequest,serviceUrl,sessionUrl, CMSUrl, cmsUser, cmsPassword);
    }

    public static final SessionChangeRequest getSessionChange_ws_cil_5(){
        SessionChangeRequest sessionChangeRequest = new SessionChangeRequest();
        ValuesListpartRequest valuesListpartRequest = new ValuesListpartRequest();
        valuesListpartRequest.setKey("BU_ID");
        valuesListpartRequest.setValue("2");
        ValuesRequest valuesRequest = new ValuesRequest();
        valuesRequest.getItem().add(valuesListpartRequest);
        sessionChangeRequest.setValues(valuesRequest);
        return sessionChangeRequest;
    }


}
