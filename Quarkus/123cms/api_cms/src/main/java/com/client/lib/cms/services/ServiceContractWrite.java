package com.client.lib.cms.services;

import api.cms.helper.Helper;
import com.client.lib.cms.models.ModContractWrite;


import com.client.lib.ericsson.ws_cmi_5.contractwrite.ContractWriteRequest;
import com.client.lib.ericsson.ws_cmi_5.contractwrite.InputAttributes;

import com.client.lib.ericsson.ws_cmi_5.sessionchange.SessionChangeRequest;
import com.client.lib.ericsson.ws_cmi_5.sessionchange.ValuesListpartRequest;
import com.client.lib.ericsson.ws_cmi_5.sessionchange.ValuesRequest;
import org.w3c.dom.Document;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.Marshaller;

import javax.xml.namespace.QName;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.soap.*;
import java.math.BigInteger;


public class ServiceContractWrite {
    public final static SOAPMessage createSOAPRequest(ModContractWrite mod, String cmsUser, String cmsPassword) throws Exception {
        ContractWriteRequest contractWriteRequest = new ContractWriteRequest();
        InputAttributes inputAttributes = new InputAttributes();
        if(mod.getIvrLangId() != null) inputAttributes.setIvrLangId(mod.getIvrLangId());
        if(mod.getCoStatus() != null) inputAttributes.setCoStatus(BigInteger.valueOf(mod.getCoStatus()));
        if(mod.getReason() != null) inputAttributes.setReason(Long.valueOf(mod.getReason()));
        if(mod.getCoDevRetention() != null) inputAttributes.setCoDevRetention(BigInteger.valueOf(mod.getCoDevRetention()));
        inputAttributes.setCoId(mod.getCoId());
        contractWriteRequest.setInputAttributes(inputAttributes);
        SessionChangeRequest sessionChangeRequest = new SessionChangeRequest();
        ValuesListpartRequest valuesListpartRequest = new ValuesListpartRequest();
        valuesListpartRequest.setKey("BU_ID");
        valuesListpartRequest.setValue("2");
        ValuesListpartRequest valuesListpartRequest1 = new ValuesListpartRequest();
        valuesListpartRequest1.setKey("PROCESS");
        valuesListpartRequest1.setValue("CX");
        ValuesRequest valuesRequest = new ValuesRequest();
        valuesRequest.getItem().add(valuesListpartRequest);
        valuesRequest.getItem().add(valuesListpartRequest1);
        sessionChangeRequest.setValues(valuesRequest);
        contractWriteRequest.setSessionChangeRequest(sessionChangeRequest);
        Document document = DocumentBuilderFactory.newInstance()
                .newDocumentBuilder()
                .newDocument();
        JAXBContext jaxbContext = JAXBContext.newInstance(ContractWriteRequest.class);
        Marshaller marshaller = jaxbContext.createMarshaller();
        marshaller.marshal(contractWriteRequest, document);
        MessageFactory messageFactory = MessageFactory.newInstance();
        SOAPMessage soapMessage = messageFactory.createMessage();
        SOAPPart soapPart = soapMessage.getSOAPPart();
        String serverURI = "http://ericsson.com/services/ws_CMI_5/contractwrite";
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
        System.out.println("request contractwrite:   "+ Helper.soapMessageToString(soapMessage));
        return soapMessage;
    }

}
