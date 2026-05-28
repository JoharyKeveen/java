package com.client.lib.cms.services;

import api.cms.helper.Helper;
import com.client.lib.cms.models.ModCustomerWrite;
import com.client.lib.ericsson.ws_cil_5.customerwrite.CustomerWriteRequest;
import com.client.lib.ericsson.ws_cil_5.customerwrite.InputAttributes;

import com.client.lib.ericsson.ws_cil_5.sessionchange.SessionChangeRequest;
import com.client.lib.ericsson.ws_cil_5.sessionchange.ValuesListpartRequest;
import com.client.lib.ericsson.ws_cil_5.sessionchange.ValuesRequest;
import org.w3c.dom.Document;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.Marshaller;
import javax.xml.namespace.QName;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.soap.*;

public class ServiceCustomerWrite {

    public final static SOAPMessage createSOAPRequest(ModCustomerWrite modCustomerWrite, String cmsUser, String cmsPassword) throws Exception {
        CustomerWriteRequest customerWriteRequest = new CustomerWriteRequest();
        InputAttributes inputAttributes = new InputAttributes();
        if(modCustomerWrite.getCsContresp() != null ) inputAttributes.setCsContresp(modCustomerWrite.getCsContresp());
        if(modCustomerWrite.getCsStatus() != null) inputAttributes.setCsStatus(modCustomerWrite.getCsStatus());
        if(modCustomerWrite.getRsCode() != null ) inputAttributes.setRsCode(modCustomerWrite.getRsCode());
        if(modCustomerWrite.getPartyRoleAssignments() != null) inputAttributes.setPartyRoleAssignments(modCustomerWrite.getPartyRoleAssignments());
        customerWriteRequest.setInputAttributes(inputAttributes);
        SessionChangeRequest sessionChangeRequest = new SessionChangeRequest();
        ValuesListpartRequest valuesListpartRequest = new ValuesListpartRequest();
        valuesListpartRequest.setKey("BU_ID");
        valuesListpartRequest.setValue("2");
        ValuesRequest valuesRequest = new ValuesRequest();
        valuesRequest.getItem().add(valuesListpartRequest);
        sessionChangeRequest.setValues(valuesRequest);
        customerWriteRequest.setSessionChangeRequest(sessionChangeRequest);
        Document document = DocumentBuilderFactory.newInstance()
                .newDocumentBuilder()
                .newDocument();
        JAXBContext jaxbContext = JAXBContext.newInstance(CustomerWriteRequest.class);
        Marshaller marshaller = jaxbContext.createMarshaller();
        marshaller.marshal(customerWriteRequest, document);
        MessageFactory messageFactory = MessageFactory.newInstance();
        SOAPMessage soapMessage = messageFactory.createMessage();
        SOAPPart soapPart = soapMessage.getSOAPPart();
        String serverURI = "http://ericsson.com/services/ws_CIL_5/customerwrite";
        // SOAP Envelope
        SOAPEnvelope envelope = soapPart.getEnvelope();
        envelope.addNamespaceDeclaration("cus", serverURI);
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

}
