package com.client.lib.cms.services;

import com.client.lib.cms.services.utils.SoapService;
import com.client.lib.ericsson.ws_cmi_5.customerpromotionsread.*;
import com.client.lib.ericsson.ws_cmi_5.sessionchange.SessionChangeRequest;
import com.client.lib.ericsson.ws_cmi_5.sessionchange.ValuesListpartRequest;
import com.client.lib.ericsson.ws_cmi_5.sessionchange.ValuesRequest;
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

public class ServiceCustomerPromotionsRead {

    public final static SOAPMessage createSOAPRequest(Long csId, Date dateTo, Long ppPurpose, String cmsUser, String cmsPassword) throws Exception {
        CustomerPromotionsReadRequest customerPromotionsReadRequest = new CustomerPromotionsReadRequest();
        InputAttributes inputAttributes = new InputAttributes();
        CustomerPromotionsReadInputDTO customerPromotionsReadInputDTO = new CustomerPromotionsReadInputDTO();
        ReferenceDTO referenceDTO = new ReferenceDTO();
        if(csId != null) referenceDTO.setPrivateKey(csId);
        customerPromotionsReadInputDTO.setCustomer(referenceDTO);
        if(dateTo !=null) customerPromotionsReadInputDTO.setDateTo(getXMLGregorianCalendarFromDate(dateTo));
        if(ppPurpose !=null) customerPromotionsReadInputDTO.setPpPurpose(ppPurpose);
        inputAttributes.setCustomerPromotionsReadInputDTO(customerPromotionsReadInputDTO);
        customerPromotionsReadRequest.setInputAttributes(inputAttributes);
        SessionChangeRequest sessionChangeRequest = new SessionChangeRequest();
        ValuesListpartRequest valuesListpartRequest = new ValuesListpartRequest();
        valuesListpartRequest.setKey("BU_ID");
        valuesListpartRequest.setValue("2");
        ValuesRequest valuesRequest = new ValuesRequest();
        valuesRequest.getItem().add(valuesListpartRequest);
        sessionChangeRequest.setValues(valuesRequest);
        customerPromotionsReadRequest.setSessionChangeRequest(sessionChangeRequest);
        Document document = DocumentBuilderFactory.newInstance()
                .newDocumentBuilder()
                .newDocument();
        JAXBContext jaxbContext = JAXBContext.newInstance(CustomerPromotionsReadRequest.class);
        Marshaller marshaller = jaxbContext.createMarshaller();
        marshaller.marshal(customerPromotionsReadRequest, document);
        MessageFactory messageFactory = MessageFactory.newInstance();
        SOAPMessage soapMessage = messageFactory.createMessage();
        SOAPPart soapPart = soapMessage.getSOAPPart();
        String serverURI = "";
        // SOAP Envelope
        SOAPEnvelope envelope = soapPart.getEnvelope();
        envelope.addNamespaceDeclaration("con", serverURI);
        serverURI = "http://ericsson.com/services/ws_CIL_5/sessionchange";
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


    public final static CustomerPromotionsReadResponse getCustomerPromotionsRead(Long csId, Date dateTo,Long ppPurpose, String CMSUrl, String cmsUser, String cmsPassword) throws Exception {
        InputAttributes inputAttributes = new InputAttributes();
        CustomerPromotionsReadInputDTO customerPromotionsReadInputDTO = new CustomerPromotionsReadInputDTO();
        ReferenceDTO referenceDTO = new ReferenceDTO();
        if(csId != null) referenceDTO.setPrivateKey(csId);
        customerPromotionsReadInputDTO.setCustomer(referenceDTO);
        if(dateTo != null) customerPromotionsReadInputDTO.setDateTo(getXMLGregorianCalendarFromDate(dateTo));
        if(ppPurpose != null) customerPromotionsReadInputDTO.setPpPurpose(ppPurpose);
        inputAttributes.setCustomerPromotionsReadInputDTO(customerPromotionsReadInputDTO);
        return (CustomerPromotionsReadResponse) call(inputAttributes,CMSUrl,cmsUser,cmsPassword);
    }

    private final static Object call(final InputAttributes inputAttributes, String CMSUrl, String cmsUser, String cmsPassword) throws Exception {
        CustomerPromotionsReadRequest customerPromotionsReadRequest = new CustomerPromotionsReadRequest();
        customerPromotionsReadRequest.setInputAttributes(inputAttributes);
        customerPromotionsReadRequest.setSessionChangeRequest(getSessionChange());
        return  SoapService.Call(customerPromotionsReadRequest,CustomerPromotionsReadResponse.class,"","", CMSUrl,cmsUser,cmsPassword);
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
