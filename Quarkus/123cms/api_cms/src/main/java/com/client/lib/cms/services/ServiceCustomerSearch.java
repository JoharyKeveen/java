package com.client.lib.cms.services;


import com.client.lib.cms.services.utils.SoapService;
import com.client.lib.ericsson.ws_cil_5.customerssearch.CustomersSearchRequest;

import com.client.lib.ericsson.ws_cil_5.customerssearch.CustomersSearchResponse;
import com.client.lib.ericsson.ws_cil_5.customerssearch.InputAttributes;
import com.client.lib.ericsson.ws_cil_5.sessionchange.SessionChangeRequest;
import com.client.lib.ericsson.ws_cil_5.sessionchange.ValuesListpartRequest;
import com.client.lib.ericsson.ws_cil_5.sessionchange.ValuesRequest;
import org.w3c.dom.Document;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.Marshaller;
import javax.xml.namespace.QName;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.soap.*;
import java.math.BigInteger;

public class ServiceCustomerSearch {

    public final static SOAPMessage createSOAPRequest(String adrIdno,String csCode, String csIdPub, String adrLname,String adrFname,Boolean flagCase,String partyType,String csStatus,Long srchCount, String cmsUser, String cmsPassword) throws Exception {
        CustomersSearchRequest customerReadRequest = new CustomersSearchRequest();
        InputAttributes inputAttributes = new InputAttributes();
        if(csCode != null) inputAttributes.setCsCode(csCode);
        if(csIdPub != null) inputAttributes.setCsIdPub(csIdPub);
        if(adrIdno != null) inputAttributes.setAdrIdno(adrIdno);
        if(adrLname != null) inputAttributes.setAdrLname(adrLname);
        if(adrFname != null) inputAttributes.setAdrFname(adrFname);
        if(flagCase != null) inputAttributes.setFlagCase(flagCase);
        if(partyType != null) inputAttributes.setPartyType(partyType);
        if(csStatus != null) inputAttributes.setCsStatus(csStatus);
        if(srchCount != null) inputAttributes.setSrchCount(BigInteger.valueOf(srchCount));

        customerReadRequest.setInputAttributes(inputAttributes);
        SessionChangeRequest sessionChangeRequest = new SessionChangeRequest();
        ValuesListpartRequest valuesListpartRequest = new ValuesListpartRequest();
        valuesListpartRequest.setKey("BU_ID");
        valuesListpartRequest.setValue("2");
        ValuesRequest valuesRequest = new ValuesRequest();
        valuesRequest.getItem().add(valuesListpartRequest);
        sessionChangeRequest.setValues(valuesRequest);
        customerReadRequest.setSessionChangeRequest(sessionChangeRequest);
        Document document = DocumentBuilderFactory.newInstance()
                .newDocumentBuilder()
                .newDocument();
        JAXBContext jaxbContext = JAXBContext.newInstance(CustomersSearchRequest.class);
        Marshaller marshaller = jaxbContext.createMarshaller();
        marshaller.marshal(customerReadRequest, document);
        MessageFactory messageFactory = MessageFactory.newInstance();
        SOAPMessage soapMessage = messageFactory.createMessage();
        SOAPPart soapPart = soapMessage.getSOAPPart();
        String serverURI = "http://ericsson.com/services/ws_CIL_5/customerssearch";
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

    public final static CustomersSearchResponse getCustomerSearch(final String adrIdno,final String csCode,final String adrLname,final String adrFname,final Boolean flagCase,final String partyType,final String csStatus,final Long srchCount, String CMSUrl, String cmsUser, String cmsPassword) throws Exception {
        InputAttributes inputAttributes = new InputAttributes();
        if(csCode != null) inputAttributes.setCsCode(csCode);
        if(adrIdno != null) inputAttributes.setAdrIdno(adrIdno);
        if(adrLname != null) inputAttributes.setAdrLname(adrLname);
        if(adrFname != null) inputAttributes.setAdrFname(adrFname);
        if(flagCase != null) inputAttributes.setFlagCase(flagCase);
        if(partyType != null) inputAttributes.setPartyType(partyType);
        if(csStatus != null) inputAttributes.setCsStatus(csStatus);
        if(srchCount != null) inputAttributes.setSrchCount(BigInteger.valueOf(srchCount));
        return (CustomersSearchResponse) call(inputAttributes, CMSUrl, cmsUser, cmsPassword);
    }

    private final static Object call( final InputAttributes inputAttributes, String CMSUrl, String cmsUser, String cmsPassword) throws Exception {
        CustomersSearchRequest request = new CustomersSearchRequest();
        request.setInputAttributes(inputAttributes);
        request.setSessionChangeRequest(SoapService.getSessionChange_ws_cil_5());
        return  SoapService.Call(request,CustomersSearchResponse.class,"","", CMSUrl, cmsUser, cmsPassword);
    }
}
