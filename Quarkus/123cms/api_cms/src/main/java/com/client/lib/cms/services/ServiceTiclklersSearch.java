package com.client.lib.cms.services;

import com.client.lib.cms.services.utils.SoapService;


import com.client.lib.ericsson.ws_cmi_5.sessionchange.SessionChangeRequest;
import com.client.lib.ericsson.ws_cmi_5.sessionchange.ValuesListpartRequest;
import com.client.lib.ericsson.ws_cmi_5.sessionchange.ValuesRequest;
import com.client.lib.ericsson.ws_cmi_5.ticklerssearch.InputAttributes;
import com.client.lib.ericsson.ws_cmi_5.ticklerssearch.TicklersSearchRequest;
import com.client.lib.ericsson.ws_cmi_5.ticklerssearch.TicklersSearchResponse;
import org.w3c.dom.Document;


import javax.xml.bind.JAXBContext;
import javax.xml.bind.Marshaller;
import javax.xml.datatype.DatatypeConfigurationException;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;
import javax.xml.namespace.QName;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.soap.*;
import java.util.Date;
import java.util.GregorianCalendar;

public class ServiceTiclklersSearch {
    public final static SOAPMessage createSOAPRequest(Long csId,String coId, Date fromCreationDate,Date toCreationDate, String cmsUser, String cmsPassword) throws Exception {

        TicklersSearchRequest ticklersSearchRequest = new TicklersSearchRequest();
        InputAttributes inputAttributes = new InputAttributes();
        if(csId != null) inputAttributes.setCsId(csId);
        if(coId != null) inputAttributes.setCoId(coId);



        inputAttributes.setFromCreationDate(getXMLGregorianCalendarFromDate(fromCreationDate));
        inputAttributes.setToCreationDate(getXMLGregorianCalendarFromDate(toCreationDate));

        ticklersSearchRequest.setInputAttributes(inputAttributes);
        SessionChangeRequest sessionChangeRequest = new SessionChangeRequest();
        ValuesListpartRequest valuesListpartRequest = new ValuesListpartRequest();
        valuesListpartRequest.setKey("BU_ID");
        valuesListpartRequest.setValue("2");
        ValuesRequest valuesRequest = new ValuesRequest();
        valuesRequest.getItem().add(valuesListpartRequest);
        sessionChangeRequest.setValues(valuesRequest);
        ticklersSearchRequest.setSessionChangeRequest(sessionChangeRequest);
        Document document = DocumentBuilderFactory.newInstance()
                .newDocumentBuilder()
                .newDocument();
        JAXBContext jaxbContext = JAXBContext.newInstance(TicklersSearchRequest.class);
        Marshaller marshaller = jaxbContext.createMarshaller();
        marshaller.marshal(ticklersSearchRequest, document);
        MessageFactory messageFactory = MessageFactory.newInstance();
        SOAPMessage soapMessage = messageFactory.createMessage();
        SOAPPart soapPart = soapMessage.getSOAPPart();
        String serverURI = "";
        // SOAP Envelope
        SOAPEnvelope envelope = soapPart.getEnvelope();
        envelope.addNamespaceDeclaration("con", serverURI);
        serverURI = "http://ericsson.com/services/ws_CMI_5/sessionchange";
        envelope.addNamespaceDeclaration("ses", serverURI);
        // SOAP Body
        SOAPBody soapBody = envelope.getBody();
        soapBody.addDocument(document);
        // SOAP Header
        SOAPHeader soapHeader = envelope.getHeader();
        SOAPElement security =
                soapHeader.addChildElement("Security", "wsse", "http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-secext-1.0.xsd");
        SOAPElement usernameToken =
                security.addChildElement("UsernameToken", "wsse");
        usernameToken.addAttribute(new QName("xmlns:wsu"), "http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-wssecurity-utility-1.0.xsd");
        SOAPElement username =
                usernameToken.addChildElement("Username", "wsse");
        username.addTextNode(cmsUser);
        SOAPElement password =
                usernameToken.addChildElement("Password", "wsse");
        password.setAttribute("Type", "http://docs.oasis-open.org/wss/2004/01/oasis-200401-wss-username-token-profile-1.0#PasswordText");
        password.addTextNode(cmsPassword);
        soapMessage.saveChanges();

        return soapMessage;
    }


    public final static TicklersSearchResponse getTicklersSearch (final Long csId, String coId, Date fromCreationDate, Date toCreationDate, String CMSUrl, String cmsUser, String cmsPassword) throws Exception {
        InputAttributes inputAttributes = new InputAttributes();
        if(csId != null) inputAttributes.setCsId(csId);
        if(coId != null) inputAttributes.setCoId(coId);
        if(fromCreationDate != null) inputAttributes.setFromCreationDate(getXMLGregorianCalendarFromDate(fromCreationDate));
        if(toCreationDate != null) inputAttributes.setToCreationDate(getXMLGregorianCalendarFromDate(toCreationDate));

        return (TicklersSearchResponse) call(inputAttributes, CMSUrl, cmsUser, cmsPassword);
    }

    private final static Object call(final InputAttributes inputAttributes, String CMSUrl, String cmsUser, String cmsPassword) throws Exception {
        TicklersSearchRequest request = new TicklersSearchRequest();
        request.setInputAttributes(inputAttributes);
        request.setSessionChangeRequest(getSessionChange());
        return  SoapService.Call(request,TicklersSearchResponse.class,"","", CMSUrl, cmsUser, cmsPassword);
    }

    public final static XMLGregorianCalendar getXMLGregorianCalendarFromDate(Date date) throws DatatypeConfigurationException {
        if(date != null){
            GregorianCalendar c = new GregorianCalendar();
            c.setTime(date);
            return DatatypeFactory.newInstance().newXMLGregorianCalendar(c);
        }
        return null;
    }
    public static final SessionChangeRequest getSessionChange(){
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
