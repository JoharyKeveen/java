package com.client.lib.cms.services;

import com.client.lib.ericsson.ws_cil_5.directorynumberstatuswrite.DirectoryNumberStatusWriteRequest;
import com.client.lib.ericsson.ws_cil_5.directorynumberstatuswrite.InputAttributes;
import com.client.lib.ericsson.ws_cil_5.sessionchange.SessionChangeRequest;
import com.client.lib.ericsson.ws_cil_5.sessionchange.ValuesListpartRequest;
import org.w3c.dom.Document;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.Marshaller;
import javax.xml.namespace.QName;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.soap.*;

public class ServiceDirectoryNumberStatusWrite {

    public final static SOAPMessage createSOAPRequest(Long plcode, Long plnetId, String dnNum, String status , String cmsUser, String cmsPassword) throws Exception {
        DirectoryNumberStatusWriteRequest directoryNumberStatusWriteRequest = new DirectoryNumberStatusWriteRequest();
        InputAttributes inputAttributes = new InputAttributes();
        if(plcode != null) inputAttributes.setPlcode(plcode);
        if(plnetId != null) inputAttributes.setPlnetId(plnetId);
        if(dnNum != null ) inputAttributes.setDnNum(dnNum);
        if(status != null) inputAttributes.setStatus(status);
        directoryNumberStatusWriteRequest.setInputAttributes(inputAttributes);
        SessionChangeRequest sessionChangeRequest = new SessionChangeRequest();
        ValuesListpartRequest valuesListpartRequest = new ValuesListpartRequest();
        valuesListpartRequest.setKey("BU_ID");
        valuesListpartRequest.setValue("2");

        directoryNumberStatusWriteRequest.setSessionChangeRequest(sessionChangeRequest);
        Document document = DocumentBuilderFactory.newInstance()
                .newDocumentBuilder()
                .newDocument();
        JAXBContext jaxbContext = JAXBContext.newInstance(DirectoryNumberStatusWriteRequest.class);
        Marshaller marshaller = jaxbContext.createMarshaller();
        marshaller.marshal(directoryNumberStatusWriteRequest,document);

        MessageFactory messageFactory = MessageFactory.newInstance();
        SOAPMessage soapMessage = messageFactory.createMessage();

        SOAPPart soapPart = soapMessage.getSOAPPart();

        String serverURI = " ";

        SOAPEnvelope envelope = soapPart.getEnvelope();
        envelope.addNamespaceDeclaration("con", serverURI);

        serverURI = "http://ericsson.com/services/ws_CIL_4/sessionchange";

        envelope.addNamespaceDeclaration("ses",serverURI);

        SOAPBody soapBody = envelope.getBody();
        soapBody.addDocument(document);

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
