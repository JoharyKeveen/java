package com.client.lib.cms.services;


import com.client.lib.ericsson.ws_cil_5.financialdocumentdetailread.FinancialDocumentDetailReadRequest;
import com.client.lib.ericsson.ws_cil_5.financialdocumentdetailread.InputAttributes;
import com.client.lib.ericsson.ws_cil_5.sessionchange.SessionChangeRequest;
import com.client.lib.ericsson.ws_cil_5.sessionchange.ValuesListpartRequest;
import org.w3c.dom.Document;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.Marshaller;
import javax.xml.namespace.QName;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.soap.*;

public class ServiceFinancialDocumentDetailRead {
    public final static SOAPMessage createSOAPRequest(Long documentId ,String cmsUser, String cmsPassword) throws Exception {
        FinancialDocumentDetailReadRequest financialDocumentDetailReadRequest = new FinancialDocumentDetailReadRequest();
        InputAttributes inputAttributes= new InputAttributes();
        inputAttributes.setDocumentId(documentId);
        financialDocumentDetailReadRequest.setInputAttributes(inputAttributes);

        SessionChangeRequest sessionChangeRequest = new SessionChangeRequest();
        ValuesListpartRequest valuesListpartRequest = new ValuesListpartRequest();
        valuesListpartRequest.setKey("BU_ID");
        valuesListpartRequest.setValue("2");

        financialDocumentDetailReadRequest.setSessionChangeRequest(sessionChangeRequest);
        Document document = DocumentBuilderFactory.newInstance()
                .newDocumentBuilder()
                .newDocument();
        JAXBContext jaxbContext = JAXBContext.newInstance(FinancialDocumentDetailReadRequest.class);

        Marshaller marshaller = jaxbContext.createMarshaller();
        marshaller.marshal(financialDocumentDetailReadRequest, document);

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
